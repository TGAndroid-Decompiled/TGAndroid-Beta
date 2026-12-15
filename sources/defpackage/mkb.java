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
public final class mkb implements CameraView.CameraViewDelegate, vd, uoc, eib, wz7, red, jjb {
    public final byte a;
    public final xlb b;

    public mkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void a(sj4 sj4Var) {
        gib gibVar;
        wu6 wu6Var;
        if (sj4Var != null && (gibVar = this.b.L1) != null && (wu6Var = gibVar.a1) != null) {
            sj4Var.c(new pv2(wu6Var));
        }
    }

    @Override
    public final void b(float f) {
        xlb xlbVar = this.b;
        clb clbVar = xlbVar.C0;
        if (clbVar != null) {
            xlbVar.U1 = f;
            clbVar.setZoom(f);
        }
        xlbVar.j0(true);
    }

    @Override
    public final void c(final zjb zjbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, teb tebVar, final y8b y8bVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = zjbVar.b;
                xlb xlbVar = this.b;
                if (xlbVar.L1 != null) {
                    xlbVar.Y0.x(5, true);
                    xlbVar.L1.E0 = zjbVar;
                    int i3 = xlbVar.c;
                    int i4 = dkb.a;
                    SerializedData serializedData = new SerializedData(true);
                    dkb.c(serializedData, zjbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    dkb.c(serializedData2, zjbVar);
                    mj7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    gib gibVar = xlbVar.L1;
                    gibVar.G0 = z3;
                    gibVar.H0 = z2;
                    gibVar.F0.clear();
                    xlbVar.L1.F0.addAll(arrayList);
                    gib gibVar2 = xlbVar.L1;
                    gibVar2.l = true;
                    gibVar2.v0 = inputPeer;
                    ArrayList arrayList2 = xlbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            gib gibVar3 = (gib) obj;
                            gibVar3.E0 = zjbVar;
                            ArrayList arrayList3 = gibVar3.F0;
                            gibVar3.G0 = z3;
                            gibVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            gibVar3.l = true;
                            gibVar3.v0 = inputPeer;
                        }
                    }
                    xlbVar.g(new teb(xlbVar, tebVar, (byte) 28));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final xlb xlbVar2 = this.b;
                z6f.b(strArr, strArr, new zmc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final xlb xlbVar3 = xlb.this;
                        int i5 = xlbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final y8b y8bVar2 = y8bVar;
                        if (!booleanValue) {
                            y8bVar2.run();
                            return;
                        }
                        clb clbVar = xlbVar3.C0;
                        if (clbVar != null && !clbVar.isFrontface()) {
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
                            e = glc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(zjbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.f3(new g6b(xlb.this, tLObject, tL_startLive, z7, j, z6, tL_error, y8bVar2));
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
        gib gibVar = null;
        xlb xlbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xlbVar.b.startActivity(intent);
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
                gib gibVar2 = xlbVar.L1;
                if (gibVar2 != null && !gibVar2.g && ((!gibVar2.n || gibVar2.u) && gibVar2.c)) {
                    mj7.s1(xlbVar.c).O1().w.b(xlbVar.L1);
                    xlbVar.L1 = null;
                } else {
                    gibVar = gibVar2;
                }
                if (gibVar != null && (gibVar.o || gibVar.g || (gibVar.n && !gibVar.u))) {
                    xlbVar.p(true);
                    return;
                } else {
                    xlbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xlbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xlbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xlbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    cg4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = xlbVar.c;
                gib gibVar3 = xlbVar.L1;
                if (gibVar3 != null) {
                    gibVar3.D0 = mj7.s1(i2).m5();
                    xlbVar.W1 = !xlbVar.L1.c;
                    xlbVar.g(null);
                    xlbVar.j();
                    xlbVar.k();
                    xlbVar.x();
                    gib gibVar4 = xlbVar.L1;
                    gibVar4.i(true);
                    gibVar4.C0 = xlbVar.d1.getText();
                    xlbVar.L1 = null;
                    xlbVar.W(gibVar4, true);
                    au3 au3Var = mj7.s1(i2).O1().w;
                    if (gibVar4.c) {
                        au3Var.d(gibVar4);
                    } else {
                        ArrayList arrayList = au3Var.b;
                        if (!gibVar4.u) {
                            au3Var.e(gibVar4);
                            gibVar4.b = Utilities.b.nextLong();
                            zt3 zt3Var = new zt3(gibVar4);
                            arrayList.remove(gibVar4);
                            arrayList.add(0, gibVar4);
                            au3Var.a(zt3Var);
                        }
                    }
                    xlbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        xlb xlbVar = this.b;
        String B = xlbVar.B();
        String str = null;
        if (TextUtils.equals(B, xlbVar.E())) {
            B = null;
        }
        if (xlbVar.g0 == 0) {
            str = B;
        }
        xlbVar.e0(str);
        sed sedVar = xlbVar.W0;
        if (sedVar != null) {
            xlbVar.U1 = 0.0f;
            sedVar.b(false, 0.0f);
        }
        xlbVar.m0(true);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.a;
        xlb xlbVar = this.b;
        xlbVar.Z = i;
        xlbVar.a0 = I0.b;
        xlbVar.b0 = I0.c;
        xlbVar.c0 = I0.d;
        xlbVar.n.requestLayout();
        return pdd.b;
    }
}
