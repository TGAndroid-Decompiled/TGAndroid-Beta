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
public final class aib implements CameraView.CameraViewDelegate, td, gmc, sfb, by7, ccd, xgb {
    public final byte a;
    public final kjb b;

    public aib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void a(zi4 zi4Var) {
        ufb ufbVar;
        et6 et6Var;
        if (zi4Var != null && (ufbVar = this.b.L1) != null && (et6Var = ufbVar.a1) != null) {
            zi4Var.c(new ad3(et6Var, (byte) 5));
        }
    }

    @Override
    public final void b(float f) {
        kjb kjbVar = this.b;
        pib pibVar = kjbVar.C0;
        if (pibVar != null) {
            kjbVar.U1 = f;
            pibVar.setZoom(f);
        }
        kjbVar.j0(true);
    }

    @Override
    public final void d(final mhb mhbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, geb gebVar, final rcb rcbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = mhbVar.b;
                kjb kjbVar = this.b;
                if (kjbVar.L1 != null) {
                    kjbVar.Y0.x(5, true);
                    kjbVar.L1.E0 = mhbVar;
                    int i3 = kjbVar.c;
                    int i4 = qhb.a;
                    SerializedData serializedData = new SerializedData(true);
                    qhb.c(serializedData, mhbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    qhb.c(serializedData2, mhbVar);
                    qh7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    ufb ufbVar = kjbVar.L1;
                    ufbVar.G0 = z3;
                    ufbVar.H0 = z2;
                    ufbVar.F0.clear();
                    kjbVar.L1.F0.addAll(arrayList);
                    ufb ufbVar2 = kjbVar.L1;
                    ufbVar2.l = true;
                    ufbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = kjbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            ufb ufbVar3 = (ufb) obj;
                            ufbVar3.E0 = mhbVar;
                            ArrayList arrayList3 = ufbVar3.F0;
                            ufbVar3.G0 = z3;
                            ufbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            ufbVar3.l = true;
                            ufbVar3.v0 = inputPeer;
                        }
                    }
                    kjbVar.g(new geb(kjbVar, gebVar, (byte) 17));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final kjb kjbVar2 = this.b;
                h4f.b(strArr, strArr, new mkc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final kjb kjbVar3 = kjb.this;
                        int i5 = kjbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final rcb rcbVar2 = rcbVar;
                        if (!booleanValue) {
                            rcbVar2.run();
                            return;
                        }
                        pib pibVar = kjbVar3.C0;
                        if (pibVar != null && !pibVar.isFrontface()) {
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
                            e = ai3.m(inputPeer3);
                        } else {
                            e = uic.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(mhbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                ul.e3(new z3b(kjb.this, tLObject, tL_startLive, z7, j, z6, tL_error, rcbVar2));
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
    public final void onCameraInit() {
        kjb kjbVar = this.b;
        String B = kjbVar.B();
        String str = null;
        if (TextUtils.equals(B, kjbVar.E())) {
            B = null;
        }
        if (kjbVar.g0 == 0) {
            str = B;
        }
        kjbVar.e0(str);
        dcd dcdVar = kjbVar.W0;
        if (dcdVar != null) {
            kjbVar.U1 = 0.0f;
            dcdVar.b(false, 0.0f);
        }
        kjbVar.m0(true);
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        ufb ufbVar = null;
        kjb kjbVar = this.b;
        switch (b) {
            case 1:
                kjbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    kjbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                ufb ufbVar2 = kjbVar.L1;
                if (ufbVar2 != null && !ufbVar2.g && ((!ufbVar2.n || ufbVar2.u) && ufbVar2.c)) {
                    qh7.s1(kjbVar.c).O1().w.b(kjbVar.L1);
                    kjbVar.L1 = null;
                } else {
                    ufbVar = ufbVar2;
                }
                if (ufbVar != null && (ufbVar.o || ufbVar.g || (ufbVar.n && !ufbVar.u))) {
                    kjbVar.p(true);
                    return;
                } else {
                    kjbVar.J(0, true);
                    return;
                }
            case 3:
                kjbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    kjbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    kjbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 6:
                kjbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    kjbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    if4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = kjbVar.c;
                ufb ufbVar3 = kjbVar.L1;
                if (ufbVar3 != null) {
                    ufbVar3.D0 = qh7.s1(i2).m5();
                    kjbVar.W1 = !kjbVar.L1.c;
                    kjbVar.g(null);
                    kjbVar.j();
                    kjbVar.k();
                    kjbVar.x();
                    ufb ufbVar4 = kjbVar.L1;
                    ufbVar4.i(true);
                    ufbVar4.C0 = kjbVar.d1.getText();
                    kjbVar.L1 = null;
                    kjbVar.W(ufbVar4, true);
                    ht3 ht3Var = qh7.s1(i2).O1().w;
                    if (ufbVar4.c) {
                        ht3Var.d(ufbVar4);
                    } else {
                        ArrayList arrayList = ht3Var.b;
                        if (!ufbVar4.u) {
                            ht3Var.e(ufbVar4);
                            ufbVar4.b = Utilities.b.nextLong();
                            gt3 gt3Var = new gt3(ufbVar4);
                            arrayList.remove(ufbVar4);
                            arrayList.add(0, ufbVar4);
                            ht3Var.a(gt3Var);
                        }
                    }
                    kjbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.a;
        kjb kjbVar = this.b;
        kjbVar.Z = i;
        kjbVar.a0 = I0.b;
        kjbVar.b0 = I0.c;
        kjbVar.c0 = I0.d;
        kjbVar.n.requestLayout();
        return zad.b;
    }
}
