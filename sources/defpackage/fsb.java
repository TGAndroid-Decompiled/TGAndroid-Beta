package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class fsb implements CameraView.CameraViewDelegate, wd, wxc, ypb, i68, epd, crb {
    public final byte a;
    public final qtb b;

    public fsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        int i = I0.a;
        qtb qtbVar = this.b;
        qtbVar.c0 = i;
        qtbVar.d0 = I0.b;
        qtbVar.e0 = I0.c;
        qtbVar.f0 = I0.d;
        qtbVar.n.requestLayout();
        return cod.b;
    }

    @Override
    public final void a(gn4 gn4Var) {
        aqb aqbVar;
        r07 r07Var;
        if (gn4Var != null && (aqbVar = this.b.O1) != null && (r07Var = aqbVar.a1) != null) {
            gn4Var.c(new hn4(r07Var, (byte) 0));
        }
    }

    @Override
    public final void b(float f) {
        qtb qtbVar = this.b;
        wsb wsbVar = qtbVar.F0;
        if (wsbVar != null) {
            qtbVar.X1 = f;
            wsbVar.setZoom(f);
        }
        qtbVar.j0(true);
    }

    @Override
    public final void c(final srb srbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, hob hobVar, final ibb ibbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = srbVar.b;
                qtb qtbVar = this.b;
                if (qtbVar.O1 != null) {
                    qtbVar.b1.x(5, true);
                    qtbVar.O1.E0 = srbVar;
                    int i3 = qtbVar.c;
                    int i4 = wrb.a;
                    SerializedData serializedData = new SerializedData(true);
                    wrb.c(serializedData, srbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    wrb.c(serializedData2, srbVar);
                    ep7.s1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    aqb aqbVar = qtbVar.O1;
                    aqbVar.G0 = z3;
                    aqbVar.H0 = z2;
                    aqbVar.F0.clear();
                    qtbVar.O1.F0.addAll(arrayList);
                    aqb aqbVar2 = qtbVar.O1;
                    aqbVar2.l = true;
                    aqbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = qtbVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            aqb aqbVar3 = (aqb) obj;
                            aqbVar3.E0 = srbVar;
                            ArrayList arrayList3 = aqbVar3.F0;
                            aqbVar3.G0 = z3;
                            aqbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            aqbVar3.l = true;
                            aqbVar3.v0 = inputPeer;
                        }
                    }
                    qtbVar.g(new hob(qtbVar, hobVar, (byte) 13));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final qtb qtbVar2 = this.b;
                uhf.b(strArr, strArr, new yvc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final qtb qtbVar3 = qtb.this;
                        int i5 = qtbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ibb ibbVar2 = ibbVar;
                        if (!booleanValue) {
                            ibbVar2.run();
                            return;
                        }
                        wsb wsbVar = qtbVar3.F0;
                        if (wsbVar != null && !wsbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final TL_stories.TL_startLive tL_startLive = new TL_stories.TL_startLive();
                        tL_startLive.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer3 = inputPeer;
                        if (inputPeer3 == null) {
                            inputPeer2 = new TLRPC.TL_inputPeerSelf();
                        } else {
                            inputPeer2 = inputPeer3;
                        }
                        tL_startLive.peer = inputPeer2;
                        if (inputPeer3 != null && !(inputPeer3 instanceof TLRPC.TL_inputPeerSelf)) {
                            e = gl3.m(inputPeer3);
                        } else {
                            e = ztc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(srbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                cm.f3(new ceb(qtb.this, tLObject, tL_startLive, z7, j, z6, tL_error, ibbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        qtb qtbVar = this.b;
        String B = qtbVar.B();
        String str = null;
        if (TextUtils.equals(B, qtbVar.E())) {
            B = null;
        }
        if (qtbVar.j0 == 0) {
            str = B;
        }
        qtbVar.e0(str);
        fpd fpdVar = qtbVar.Z0;
        if (fpdVar != null) {
            qtbVar.X1 = 0.0f;
            fpdVar.b(false, 0.0f);
        }
        qtbVar.m0(true);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        aqb aqbVar = null;
        qtb qtbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qtbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                aqb aqbVar2 = qtbVar.O1;
                if (aqbVar2 != null && !aqbVar2.g && ((!aqbVar2.n || aqbVar2.u) && aqbVar2.c)) {
                    ep7.s1(qtbVar.c).O1().w.b(qtbVar.O1);
                    qtbVar.O1 = null;
                } else {
                    aqbVar = aqbVar2;
                }
                if (aqbVar != null && (aqbVar.o || aqbVar.g || (aqbVar.n && !aqbVar.u))) {
                    qtbVar.p(true);
                    return;
                } else {
                    qtbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qtbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qtbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qtbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = qtbVar.c;
                aqb aqbVar3 = qtbVar.O1;
                if (aqbVar3 != null) {
                    aqbVar3.D0 = ep7.s1(i2).m5();
                    qtbVar.Z1 = !qtbVar.O1.c;
                    qtbVar.g(null);
                    qtbVar.j();
                    qtbVar.k();
                    qtbVar.x();
                    aqb aqbVar4 = qtbVar.O1;
                    aqbVar4.i(true);
                    aqbVar4.C0 = qtbVar.g1.getText();
                    qtbVar.O1 = null;
                    qtbVar.W(aqbVar4, true);
                    qw3 qw3Var = ep7.s1(i2).O1().w;
                    if (aqbVar4.c) {
                        qw3Var.d(aqbVar4);
                    } else {
                        ArrayList arrayList = qw3Var.b;
                        if (!aqbVar4.u) {
                            qw3Var.e(aqbVar4);
                            aqbVar4.b = Utilities.b.nextLong();
                            pw3 pw3Var = new pw3(aqbVar4);
                            arrayList.remove(aqbVar4);
                            arrayList.add(0, aqbVar4);
                            qw3Var.a(pw3Var);
                        }
                    }
                    qtbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
