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
public final class mmb implements CameraView.CameraViewDelegate, vd, asc, fkb, l18, did, jlb {
    public final byte a;
    public final xnb b;

    public mmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        int i = J0.a;
        xnb xnbVar = this.b;
        xnbVar.Z = i;
        xnbVar.a0 = J0.b;
        xnbVar.b0 = J0.c;
        xnbVar.c0 = J0.d;
        xnbVar.n.requestLayout();
        return bhd.b;
    }

    @Override
    public final void a(oj4 oj4Var) {
        hkb hkbVar;
        zv6 zv6Var;
        if (oj4Var != null && (hkbVar = this.b.L1) != null && (zv6Var = hkbVar.a1) != null) {
            oj4Var.c(new cq6(zv6Var, (byte) 28));
        }
    }

    @Override
    public final void b(float f) {
        xnb xnbVar = this.b;
        cnb cnbVar = xnbVar.C0;
        if (cnbVar != null) {
            xnbVar.U1 = f;
            cnbVar.setZoom(f);
        }
        xnbVar.j0(true);
    }

    @Override
    public final void c(final zlb zlbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, ijb ijbVar, final mcb mcbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = zlbVar.b;
                xnb xnbVar = this.b;
                if (xnbVar.L1 != null) {
                    xnbVar.Y0.x(5, true);
                    xnbVar.L1.E0 = zlbVar;
                    int i3 = xnbVar.c;
                    int i4 = dmb.a;
                    SerializedData serializedData = new SerializedData(true);
                    dmb.c(serializedData, zlbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    dmb.c(serializedData2, zlbVar);
                    pk7.u1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    hkb hkbVar = xnbVar.L1;
                    hkbVar.G0 = z3;
                    hkbVar.H0 = z2;
                    hkbVar.F0.clear();
                    xnbVar.L1.F0.addAll(arrayList);
                    hkb hkbVar2 = xnbVar.L1;
                    hkbVar2.l = true;
                    hkbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = xnbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            hkb hkbVar3 = (hkb) obj;
                            hkbVar3.E0 = zlbVar;
                            ArrayList arrayList3 = hkbVar3.F0;
                            hkbVar3.G0 = z3;
                            hkbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            hkbVar3.l = true;
                            hkbVar3.v0 = inputPeer;
                        }
                    }
                    xnbVar.g(new ijb(xnbVar, ijbVar, (byte) 9));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final xnb xnbVar2 = this.b;
                iaf.b(strArr, strArr, new cqc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final xnb xnbVar3 = xnb.this;
                        int i5 = xnbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final mcb mcbVar2 = mcbVar;
                        if (!booleanValue) {
                            mcbVar2.run();
                            return;
                        }
                        cnb cnbVar = xnbVar3.C0;
                        if (cnbVar != null && !cnbVar.isFrontface()) {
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
                            e = qi3.m(inputPeer3);
                        } else {
                            e = znc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(zlbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.g3(new d8b(xnb.this, tLObject, tL_startLive, z7, j, z6, tL_error, mcbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        xnb xnbVar = this.b;
        String B = xnbVar.B();
        String str = null;
        if (TextUtils.equals(B, xnbVar.E())) {
            B = null;
        }
        if (xnbVar.g0 == 0) {
            str = B;
        }
        xnbVar.e0(str);
        eid eidVar = xnbVar.W0;
        if (eidVar != null) {
            xnbVar.U1 = 0.0f;
            eidVar.b(false, 0.0f);
        }
        xnbVar.m0(true);
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        hkb hkbVar = null;
        xnb xnbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xnbVar.b.startActivity(intent);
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
                hkb hkbVar2 = xnbVar.L1;
                if (hkbVar2 != null && !hkbVar2.g && ((!hkbVar2.n || hkbVar2.u) && hkbVar2.c)) {
                    pk7.u1(xnbVar.c).Q1().w.b(xnbVar.L1);
                    xnbVar.L1 = null;
                } else {
                    hkbVar = hkbVar2;
                }
                if (hkbVar != null && (hkbVar.o || hkbVar.g || (hkbVar.n && !hkbVar.u))) {
                    xnbVar.p(true);
                    return;
                } else {
                    xnbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xnbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xnbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xnbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = xnbVar.c;
                hkb hkbVar3 = xnbVar.L1;
                if (hkbVar3 != null) {
                    hkbVar3.D0 = pk7.u1(i2).o5();
                    xnbVar.W1 = !xnbVar.L1.c;
                    xnbVar.g(null);
                    xnbVar.j();
                    xnbVar.k();
                    xnbVar.x();
                    hkb hkbVar4 = xnbVar.L1;
                    hkbVar4.i(true);
                    hkbVar4.C0 = xnbVar.d1.getText();
                    xnbVar.L1 = null;
                    xnbVar.W(hkbVar4, true);
                    du3 du3Var = pk7.u1(i2).Q1().w;
                    if (hkbVar4.c) {
                        du3Var.d(hkbVar4);
                    } else {
                        ArrayList arrayList = du3Var.b;
                        if (!hkbVar4.u) {
                            du3Var.e(hkbVar4);
                            hkbVar4.b = Utilities.b.nextLong();
                            cu3 cu3Var = new cu3(hkbVar4);
                            arrayList.remove(hkbVar4);
                            arrayList.add(0, hkbVar4);
                            du3Var.a(cu3Var);
                        }
                    }
                    xnbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
