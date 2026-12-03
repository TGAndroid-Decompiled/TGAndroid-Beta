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
public final class dgb implements CameraView.CameraViewDelegate, md, jkc, tdb, kw7, had, zeb {
    public final byte a;
    public final nhb b;

    public dgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void a(li4 li4Var) {
        vdb vdbVar;
        ms6 ms6Var;
        if (li4Var != null && (vdbVar = this.b.L1) != null && (ms6Var = vdbVar.a1) != null) {
            li4Var.c(new nz3(ms6Var, (byte) 2));
        }
    }

    @Override
    public final void b(float f) {
        nhb nhbVar = this.b;
        sgb sgbVar = nhbVar.C0;
        if (sgbVar != null) {
            nhbVar.U1 = f;
            sgbVar.setZoom(f);
        }
        nhbVar.j0(true);
    }

    @Override
    public final void c(final pfb pfbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, heb hebVar, final ncb ncbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = pfbVar.b;
                nhb nhbVar = this.b;
                if (nhbVar.L1 != null) {
                    nhbVar.Y0.x(5, true);
                    nhbVar.L1.E0 = pfbVar;
                    int i3 = nhbVar.c;
                    int i4 = tfb.a;
                    SerializedData serializedData = new SerializedData(true);
                    tfb.c(serializedData, pfbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    tfb.c(serializedData2, pfbVar);
                    yg7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    vdb vdbVar = nhbVar.L1;
                    vdbVar.G0 = z3;
                    vdbVar.H0 = z2;
                    vdbVar.F0.clear();
                    nhbVar.L1.F0.addAll(arrayList);
                    vdb vdbVar2 = nhbVar.L1;
                    vdbVar2.l = true;
                    vdbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = nhbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            vdb vdbVar3 = (vdb) obj;
                            vdbVar3.E0 = pfbVar;
                            ArrayList arrayList3 = vdbVar3.F0;
                            vdbVar3.G0 = z3;
                            vdbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            vdbVar3.l = true;
                            vdbVar3.v0 = inputPeer;
                        }
                    }
                    nhbVar.g(new heb(nhbVar, hebVar, (byte) 6));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final nhb nhbVar2 = this.b;
                h2f.b(strArr, strArr, new pic() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final nhb nhbVar3 = nhb.this;
                        int i5 = nhbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ncb ncbVar2 = ncbVar;
                        if (!booleanValue) {
                            ncbVar2.run();
                            return;
                        }
                        sgb sgbVar = nhbVar3.C0;
                        if (sgbVar != null && !sgbVar.isFrontface()) {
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
                            e = uh3.m(inputPeer3);
                        } else {
                            e = xgc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(pfbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                ol.d3(new c2b(nhb.this, tLObject, tL_startLive, z7, j, z6, tL_error, ncbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        vdb vdbVar = null;
        nhb nhbVar = this.b;
        switch (b) {
            case 1:
                nhbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nhbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                vdb vdbVar2 = nhbVar.L1;
                if (vdbVar2 != null && !vdbVar2.g && ((!vdbVar2.n || vdbVar2.u) && vdbVar2.c)) {
                    yg7.s1(nhbVar.c).O1().w.b(nhbVar.L1);
                    nhbVar.L1 = null;
                } else {
                    vdbVar = vdbVar2;
                }
                if (vdbVar != null && (vdbVar.o || vdbVar.g || (vdbVar.n && !vdbVar.u))) {
                    nhbVar.p(true);
                    return;
                } else {
                    nhbVar.J(0, true);
                    return;
                }
            case 3:
                nhbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nhbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nhbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
            case 6:
                nhbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nhbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = nhbVar.c;
                vdb vdbVar3 = nhbVar.L1;
                if (vdbVar3 != null) {
                    vdbVar3.D0 = yg7.s1(i2).k5();
                    nhbVar.W1 = !nhbVar.L1.c;
                    nhbVar.g(null);
                    nhbVar.j();
                    nhbVar.k();
                    nhbVar.x();
                    vdb vdbVar4 = nhbVar.L1;
                    vdbVar4.i(true);
                    vdbVar4.C0 = nhbVar.d1.getText();
                    nhbVar.L1 = null;
                    nhbVar.W(vdbVar4, true);
                    bt3 bt3Var = yg7.s1(i2).O1().w;
                    if (vdbVar4.c) {
                        bt3Var.d(vdbVar4);
                    } else {
                        ArrayList arrayList = bt3Var.b;
                        if (!vdbVar4.u) {
                            bt3Var.e(vdbVar4);
                            vdbVar4.b = Utilities.b.nextLong();
                            at3 at3Var = new at3(vdbVar4);
                            arrayList.remove(vdbVar4);
                            arrayList.add(0, vdbVar4);
                            bt3Var.a(at3Var);
                        }
                    }
                    nhbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        nhb nhbVar = this.b;
        String B = nhbVar.B();
        String str = null;
        if (TextUtils.equals(B, nhbVar.E())) {
            B = null;
        }
        if (nhbVar.g0 == 0) {
            str = B;
        }
        nhbVar.e0(str);
        iad iadVar = nhbVar.W0;
        if (iadVar != null) {
            nhbVar.U1 = 0.0f;
            iadVar.b(false, 0.0f);
        }
        nhbVar.m0(true);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.a;
        nhb nhbVar = this.b;
        nhbVar.Z = i;
        nhbVar.a0 = I0.b;
        nhbVar.b0 = I0.c;
        nhbVar.c0 = I0.d;
        nhbVar.n.requestLayout();
        return d9d.b;
    }
}
