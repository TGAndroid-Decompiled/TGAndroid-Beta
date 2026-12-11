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
public final class pib implements CameraView.CameraViewDelegate, ud, rmc, igb, ty7, ncd, nhb {
    public final byte a;
    public final bkb b;

    public pib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.a;
        bkb bkbVar = this.b;
        bkbVar.Z = i;
        bkbVar.a0 = I0.b;
        bkbVar.b0 = I0.c;
        bkbVar.c0 = I0.d;
        bkbVar.n.requestLayout();
        return kbd.b;
    }

    @Override
    public final void a(cj4 cj4Var) {
        kgb kgbVar;
        xt6 xt6Var;
        if (cj4Var != null && (kgbVar = this.b.L1) != null && (xt6Var = kgbVar.a1) != null) {
            cj4Var.c(new dd3(xt6Var, (byte) 5));
        }
    }

    @Override
    public final void b(float f) {
        bkb bkbVar = this.b;
        gjb gjbVar = bkbVar.C0;
        if (gjbVar != null) {
            bkbVar.U1 = f;
            gjbVar.setZoom(f);
        }
        bkbVar.j0(true);
    }

    @Override
    public final void d(final cib cibVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, sdb sdbVar, final lab labVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = cibVar.b;
                bkb bkbVar = this.b;
                if (bkbVar.L1 != null) {
                    bkbVar.Y0.x(5, true);
                    bkbVar.L1.E0 = cibVar;
                    int i3 = bkbVar.c;
                    int i4 = gib.a;
                    SerializedData serializedData = new SerializedData(true);
                    gib.c(serializedData, cibVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    gib.c(serializedData2, cibVar);
                    li7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    kgb kgbVar = bkbVar.L1;
                    kgbVar.G0 = z3;
                    kgbVar.H0 = z2;
                    kgbVar.F0.clear();
                    bkbVar.L1.F0.addAll(arrayList);
                    kgb kgbVar2 = bkbVar.L1;
                    kgbVar2.l = true;
                    kgbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = bkbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            kgb kgbVar3 = (kgb) obj;
                            kgbVar3.E0 = cibVar;
                            ArrayList arrayList3 = kgbVar3.F0;
                            kgbVar3.G0 = z3;
                            kgbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            kgbVar3.l = true;
                            kgbVar3.v0 = inputPeer;
                        }
                    }
                    bkbVar.g(new sdb(bkbVar, sdbVar, (byte) 27));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final bkb bkbVar2 = this.b;
                t4f.b(strArr, strArr, new xkc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final bkb bkbVar3 = bkb.this;
                        int i5 = bkbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final lab labVar2 = labVar;
                        if (!booleanValue) {
                            labVar2.run();
                            return;
                        }
                        gjb gjbVar = bkbVar3.C0;
                        if (gjbVar != null && !gjbVar.isFrontface()) {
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
                            e = fi3.m(inputPeer3);
                        } else {
                            e = djc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(cibVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                am.f3(new q4b(bkb.this, tLObject, tL_startLive, z7, j, z6, tL_error, labVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap k(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        bkb bkbVar = this.b;
        String B = bkbVar.B();
        String str = null;
        if (TextUtils.equals(B, bkbVar.E())) {
            B = null;
        }
        if (bkbVar.g0 == 0) {
            str = B;
        }
        bkbVar.e0(str);
        ocd ocdVar = bkbVar.W0;
        if (ocdVar != null) {
            bkbVar.U1 = 0.0f;
            ocdVar.b(false, 0.0f);
        }
        bkbVar.m0(true);
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        kgb kgbVar = null;
        bkb bkbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bkbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                kgb kgbVar2 = bkbVar.L1;
                if (kgbVar2 != null && !kgbVar2.g && ((!kgbVar2.n || kgbVar2.u) && kgbVar2.c)) {
                    li7.s1(bkbVar.c).O1().w.b(bkbVar.L1);
                    bkbVar.L1 = null;
                } else {
                    kgbVar = kgbVar2;
                }
                if (kgbVar != null && (kgbVar.o || kgbVar.g || (kgbVar.n && !kgbVar.u))) {
                    bkbVar.p(true);
                    return;
                } else {
                    bkbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bkbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bkbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bkbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = bkbVar.c;
                kgb kgbVar3 = bkbVar.L1;
                if (kgbVar3 != null) {
                    kgbVar3.D0 = li7.s1(i2).m5();
                    bkbVar.W1 = !bkbVar.L1.c;
                    bkbVar.g(null);
                    bkbVar.j();
                    bkbVar.k();
                    bkbVar.x();
                    kgb kgbVar4 = bkbVar.L1;
                    kgbVar4.i(true);
                    kgbVar4.C0 = bkbVar.d1.getText();
                    bkbVar.L1 = null;
                    bkbVar.W(kgbVar4, true);
                    jt3 jt3Var = li7.s1(i2).O1().w;
                    if (kgbVar4.c) {
                        jt3Var.d(kgbVar4);
                    } else {
                        ArrayList arrayList = jt3Var.b;
                        if (!kgbVar4.u) {
                            jt3Var.e(kgbVar4);
                            kgbVar4.b = Utilities.b.nextLong();
                            it3 it3Var = new it3(kgbVar4);
                            arrayList.remove(kgbVar4);
                            arrayList.add(0, kgbVar4);
                            jt3Var.a(it3Var);
                        }
                    }
                    bkbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
