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
public final class ckb implements CameraView.CameraViewDelegate, vd, loc, uhb, sz7, ged, zib {
    public final byte a;
    public final nlb b;

    public ckb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void a(pj4 pj4Var) {
        whb whbVar;
        su6 su6Var;
        if (pj4Var != null && (whbVar = this.b.L1) != null && (su6Var = whbVar.a1) != null) {
            pj4Var.c(new pv2(su6Var));
        }
    }

    @Override
    public final void b(float f) {
        nlb nlbVar = this.b;
        skb skbVar = nlbVar.C0;
        if (skbVar != null) {
            nlbVar.U1 = f;
            skbVar.setZoom(f);
        }
        nlbVar.j0(true);
    }

    @Override
    public final void c(final pjb pjbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, efb efbVar, final u8b u8bVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = pjbVar.b;
                nlb nlbVar = this.b;
                if (nlbVar.L1 != null) {
                    nlbVar.Y0.x(5, true);
                    nlbVar.L1.E0 = pjbVar;
                    int i3 = nlbVar.c;
                    int i4 = tjb.a;
                    SerializedData serializedData = new SerializedData(true);
                    tjb.c(serializedData, pjbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    tjb.c(serializedData2, pjbVar);
                    ij7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    whb whbVar = nlbVar.L1;
                    whbVar.G0 = z3;
                    whbVar.H0 = z2;
                    whbVar.F0.clear();
                    nlbVar.L1.F0.addAll(arrayList);
                    whb whbVar2 = nlbVar.L1;
                    whbVar2.l = true;
                    whbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = nlbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            whb whbVar3 = (whb) obj;
                            whbVar3.E0 = pjbVar;
                            ArrayList arrayList3 = whbVar3.F0;
                            whbVar3.G0 = z3;
                            whbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            whbVar3.l = true;
                            whbVar3.v0 = inputPeer;
                        }
                    }
                    nlbVar.g(new efb(nlbVar, efbVar, (byte) 27));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final nlb nlbVar2 = this.b;
                n6f.b(strArr, strArr, new qmc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final nlb nlbVar3 = nlb.this;
                        int i5 = nlbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final u8b u8bVar2 = u8bVar;
                        if (!booleanValue) {
                            u8bVar2.run();
                            return;
                        }
                        skb skbVar = nlbVar3.C0;
                        if (skbVar != null && !skbVar.isFrontface()) {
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
                            e = ri3.m(inputPeer3);
                        } else {
                            e = wkc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(pjbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.f3(new c6b(nlb.this, tLObject, tL_startLive, z7, j, z6, tL_error, u8bVar2));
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
        whb whbVar = null;
        nlb nlbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nlbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                whb whbVar2 = nlbVar.L1;
                if (whbVar2 != null && !whbVar2.g && ((!whbVar2.n || whbVar2.u) && whbVar2.c)) {
                    ij7.s1(nlbVar.c).O1().w.b(nlbVar.L1);
                    nlbVar.L1 = null;
                } else {
                    whbVar = whbVar2;
                }
                if (whbVar != null && (whbVar.o || whbVar.g || (whbVar.n && !whbVar.u))) {
                    nlbVar.p(true);
                    return;
                } else {
                    nlbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nlbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nlbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nlbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = nlbVar.c;
                whb whbVar3 = nlbVar.L1;
                if (whbVar3 != null) {
                    whbVar3.D0 = ij7.s1(i2).m5();
                    nlbVar.W1 = !nlbVar.L1.c;
                    nlbVar.g(null);
                    nlbVar.j();
                    nlbVar.k();
                    nlbVar.x();
                    whb whbVar4 = nlbVar.L1;
                    whbVar4.i(true);
                    whbVar4.C0 = nlbVar.d1.getText();
                    nlbVar.L1 = null;
                    nlbVar.W(whbVar4, true);
                    xt3 xt3Var = ij7.s1(i2).O1().w;
                    if (whbVar4.c) {
                        xt3Var.d(whbVar4);
                    } else {
                        ArrayList arrayList = xt3Var.b;
                        if (!whbVar4.u) {
                            xt3Var.e(whbVar4);
                            whbVar4.b = Utilities.b.nextLong();
                            wt3 wt3Var = new wt3(whbVar4);
                            arrayList.remove(whbVar4);
                            arrayList.add(0, whbVar4);
                            xt3Var.a(wt3Var);
                        }
                    }
                    nlbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        nlb nlbVar = this.b;
        String B = nlbVar.B();
        String str = null;
        if (TextUtils.equals(B, nlbVar.E())) {
            B = null;
        }
        if (nlbVar.g0 == 0) {
            str = B;
        }
        nlbVar.e0(str);
        hed hedVar = nlbVar.W0;
        if (hedVar != null) {
            nlbVar.U1 = 0.0f;
            hedVar.b(false, 0.0f);
        }
        nlbVar.m0(true);
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.a;
        nlb nlbVar = this.b;
        nlbVar.Z = i;
        nlbVar.a0 = I0.b;
        nlbVar.b0 = I0.c;
        nlbVar.c0 = I0.d;
        nlbVar.n.requestLayout();
        return edd.b;
    }
}
