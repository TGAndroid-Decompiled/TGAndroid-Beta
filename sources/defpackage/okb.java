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
public final class okb implements CameraView.CameraViewDelegate, vd, woc, gib, yz7, ted, ljb {
    public final byte a;
    public final zlb b;

    public okb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void a(sj4 sj4Var) {
        iib iibVar;
        yu6 yu6Var;
        if (sj4Var != null && (iibVar = this.b.L1) != null && (yu6Var = iibVar.a1) != null) {
            sj4Var.c(new pv2(yu6Var));
        }
    }

    @Override
    public final void b(float f) {
        zlb zlbVar = this.b;
        elb elbVar = zlbVar.C0;
        if (elbVar != null) {
            zlbVar.U1 = f;
            elbVar.setZoom(f);
        }
        zlbVar.j0(true);
    }

    @Override
    public final void c(final bkb bkbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, veb vebVar, final g8b g8bVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = bkbVar.b;
                zlb zlbVar = this.b;
                if (zlbVar.L1 != null) {
                    zlbVar.Y0.x(5, true);
                    zlbVar.L1.E0 = bkbVar;
                    int i3 = zlbVar.c;
                    int i4 = fkb.a;
                    SerializedData serializedData = new SerializedData(true);
                    fkb.c(serializedData, bkbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    fkb.c(serializedData2, bkbVar);
                    oj7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    iib iibVar = zlbVar.L1;
                    iibVar.G0 = z3;
                    iibVar.H0 = z2;
                    iibVar.F0.clear();
                    zlbVar.L1.F0.addAll(arrayList);
                    iib iibVar2 = zlbVar.L1;
                    iibVar2.l = true;
                    iibVar2.v0 = inputPeer;
                    ArrayList arrayList2 = zlbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            iib iibVar3 = (iib) obj;
                            iibVar3.E0 = bkbVar;
                            ArrayList arrayList3 = iibVar3.F0;
                            iibVar3.G0 = z3;
                            iibVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            iibVar3.l = true;
                            iibVar3.v0 = inputPeer;
                        }
                    }
                    zlbVar.g(new veb(zlbVar, vebVar, (byte) 28));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final zlb zlbVar2 = this.b;
                b7f.b(strArr, strArr, new cnc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final zlb zlbVar3 = zlb.this;
                        int i5 = zlbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final g8b g8bVar2 = g8bVar;
                        if (!booleanValue) {
                            g8bVar2.run();
                            return;
                        }
                        elb elbVar = zlbVar3.C0;
                        if (elbVar != null && !elbVar.isFrontface()) {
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
                            e = si3.m(inputPeer3);
                        } else {
                            e = ilc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(bkbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.f3(new i6b(zlb.this, tLObject, tL_startLive, z7, j, z6, tL_error, g8bVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        iib iibVar = null;
        zlb zlbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zlbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                iib iibVar2 = zlbVar.L1;
                if (iibVar2 != null && !iibVar2.g && ((!iibVar2.n || iibVar2.u) && iibVar2.c)) {
                    oj7.s1(zlbVar.c).O1().w.b(zlbVar.L1);
                    zlbVar.L1 = null;
                } else {
                    iibVar = iibVar2;
                }
                if (iibVar != null && (iibVar.o || iibVar.g || (iibVar.n && !iibVar.u))) {
                    zlbVar.p(true);
                    return;
                } else {
                    zlbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zlbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zlbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zlbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    cg4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = zlbVar.c;
                iib iibVar3 = zlbVar.L1;
                if (iibVar3 != null) {
                    iibVar3.D0 = oj7.s1(i2).m5();
                    zlbVar.W1 = !zlbVar.L1.c;
                    zlbVar.g(null);
                    zlbVar.j();
                    zlbVar.k();
                    zlbVar.x();
                    iib iibVar4 = zlbVar.L1;
                    iibVar4.i(true);
                    iibVar4.C0 = zlbVar.d1.getText();
                    zlbVar.L1 = null;
                    zlbVar.W(iibVar4, true);
                    au3 au3Var = oj7.s1(i2).O1().w;
                    if (iibVar4.c) {
                        au3Var.d(iibVar4);
                    } else {
                        ArrayList arrayList = au3Var.b;
                        if (!iibVar4.u) {
                            au3Var.e(iibVar4);
                            iibVar4.b = Utilities.b.nextLong();
                            zt3 zt3Var = new zt3(iibVar4);
                            arrayList.remove(iibVar4);
                            arrayList.add(0, iibVar4);
                            au3Var.a(zt3Var);
                        }
                    }
                    zlbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        zlb zlbVar = this.b;
        String B = zlbVar.B();
        String str = null;
        if (TextUtils.equals(B, zlbVar.E())) {
            B = null;
        }
        if (zlbVar.g0 == 0) {
            str = B;
        }
        zlbVar.e0(str);
        ued uedVar = zlbVar.W0;
        if (uedVar != null) {
            zlbVar.U1 = 0.0f;
            uedVar.b(false, 0.0f);
        }
        zlbVar.m0(true);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.a;
        zlb zlbVar = this.b;
        zlbVar.Z = i;
        zlbVar.a0 = I0.b;
        zlbVar.b0 = I0.c;
        zlbVar.c0 = I0.d;
        zlbVar.n.requestLayout();
        return rdd.b;
    }
}
