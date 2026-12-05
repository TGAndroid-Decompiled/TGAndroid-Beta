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
public final class qhb implements CameraView.CameraViewDelegate, nd, zlc, jfb, ux7, wbd, ogb {
    public final byte a;
    public final bjb b;

    public qhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.a;
        bjb bjbVar = this.b;
        bjbVar.Z = i;
        bjbVar.a0 = I0.b;
        bjbVar.b0 = I0.c;
        bjbVar.c0 = I0.d;
        bjbVar.n.requestLayout();
        return tad.b;
    }

    @Override
    public final void a(vi4 vi4Var) {
        lfb lfbVar;
        ys6 ys6Var;
        if (vi4Var != null && (lfbVar = this.b.L1) != null && (ys6Var = lfbVar.a1) != null) {
            vi4Var.c(new or3(ys6Var));
        }
    }

    @Override
    public final void b(float f) {
        bjb bjbVar = this.b;
        gib gibVar = bjbVar.C0;
        if (gibVar != null) {
            bjbVar.U1 = f;
            gibVar.setZoom(f);
        }
        bjbVar.j0(true);
    }

    @Override
    public final void c(final dhb dhbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, xdb xdbVar, final icb icbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = dhbVar.b;
                bjb bjbVar = this.b;
                if (bjbVar.L1 != null) {
                    bjbVar.Y0.x(5, true);
                    bjbVar.L1.E0 = dhbVar;
                    int i3 = bjbVar.c;
                    int i4 = hhb.a;
                    SerializedData serializedData = new SerializedData(true);
                    hhb.c(serializedData, dhbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    hhb.c(serializedData2, dhbVar);
                    kh7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    lfb lfbVar = bjbVar.L1;
                    lfbVar.G0 = z3;
                    lfbVar.H0 = z2;
                    lfbVar.F0.clear();
                    bjbVar.L1.F0.addAll(arrayList);
                    lfb lfbVar2 = bjbVar.L1;
                    lfbVar2.l = true;
                    lfbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = bjbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            lfb lfbVar3 = (lfb) obj;
                            lfbVar3.E0 = dhbVar;
                            ArrayList arrayList3 = lfbVar3.F0;
                            lfbVar3.G0 = z3;
                            lfbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            lfbVar3.l = true;
                            lfbVar3.v0 = inputPeer;
                        }
                    }
                    bjbVar.g(new xdb(bjbVar, xdbVar, (byte) 17));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final bjb bjbVar2 = this.b;
                d4f.b(strArr, strArr, new fkc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final bjb bjbVar3 = bjb.this;
                        int i5 = bjbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final icb icbVar2 = icbVar;
                        if (!booleanValue) {
                            icbVar2.run();
                            return;
                        }
                        gib gibVar = bjbVar3.C0;
                        if (gibVar != null && !gibVar.isFrontface()) {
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
                            e = nic.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(dhbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                pl.e3(new q3b(bjb.this, tLObject, tL_startLive, z7, j, z6, tL_error, icbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap f(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        lfb lfbVar = null;
        bjb bjbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bjbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                lfb lfbVar2 = bjbVar.L1;
                if (lfbVar2 != null && !lfbVar2.g && ((!lfbVar2.n || lfbVar2.u) && lfbVar2.c)) {
                    kh7.s1(bjbVar.c).O1().w.b(bjbVar.L1);
                    bjbVar.L1 = null;
                } else {
                    lfbVar = lfbVar2;
                }
                if (lfbVar != null && (lfbVar.o || lfbVar.g || (lfbVar.n && !lfbVar.u))) {
                    bjbVar.p(true);
                    return;
                } else {
                    bjbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bjbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bjbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bjbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    ef4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = bjbVar.c;
                lfb lfbVar3 = bjbVar.L1;
                if (lfbVar3 != null) {
                    lfbVar3.D0 = kh7.s1(i2).m5();
                    bjbVar.W1 = !bjbVar.L1.c;
                    bjbVar.g(null);
                    bjbVar.j();
                    bjbVar.k();
                    bjbVar.x();
                    lfb lfbVar4 = bjbVar.L1;
                    lfbVar4.i(true);
                    lfbVar4.C0 = bjbVar.d1.getText();
                    bjbVar.L1 = null;
                    bjbVar.W(lfbVar4, true);
                    dt3 dt3Var = kh7.s1(i2).O1().w;
                    if (lfbVar4.c) {
                        dt3Var.d(lfbVar4);
                    } else {
                        ArrayList arrayList = dt3Var.b;
                        if (!lfbVar4.u) {
                            dt3Var.e(lfbVar4);
                            lfbVar4.b = Utilities.b.nextLong();
                            ct3 ct3Var = new ct3(lfbVar4);
                            arrayList.remove(lfbVar4);
                            arrayList.add(0, lfbVar4);
                            dt3Var.a(ct3Var);
                        }
                    }
                    bjbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        bjb bjbVar = this.b;
        String B = bjbVar.B();
        String str = null;
        if (TextUtils.equals(B, bjbVar.E())) {
            B = null;
        }
        if (bjbVar.g0 == 0) {
            str = B;
        }
        bjbVar.e0(str);
        xbd xbdVar = bjbVar.W0;
        if (xbdVar != null) {
            bjbVar.U1 = 0.0f;
            xbdVar.b(false, 0.0f);
        }
        bjbVar.m0(true);
    }
}
