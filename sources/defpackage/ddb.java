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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ddb implements CameraView.CameraViewDelegate, te, wlf, zab, lx7, tcg, bcb {
    public final byte a;
    public final neb b;

    public ddb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.a;
        neb nebVar = this.b;
        nebVar.c0 = i;
        nebVar.d0 = J0.b;
        nebVar.e0 = J0.c;
        nebVar.f0 = J0.d;
        nebVar.n.requestLayout();
        return qbg.b;
    }

    @Override
    public final void a(ci4 ci4Var) {
        bbb bbbVar;
        fs6 fs6Var;
        if (ci4Var != null && (bbbVar = this.b.O1) != null && (fs6Var = bbbVar.a1) != null) {
            ci4Var.c(new bn3(fs6Var, (byte) 3));
        }
    }

    @Override
    public final void b(float f) {
        neb nebVar = this.b;
        tdb tdbVar = nebVar.F0;
        if (tdbVar != null) {
            nebVar.X1 = f;
            tdbVar.setZoom(f);
        }
        nebVar.j0(true);
    }

    @Override
    public final void c(final rcb rcbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final h4c h4cVar, final int i, q8b q8bVar, final jva jvaVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = rcbVar.b;
                neb nebVar = this.b;
                if (nebVar.O1 != null) {
                    nebVar.b1.x(5, true);
                    nebVar.O1.E0 = rcbVar;
                    int i3 = nebVar.c;
                    int i4 = ra1.b;
                    SerializedData serializedData = new SerializedData(true);
                    ra1.c(serializedData, rcbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ra1.c(serializedData2, rcbVar);
                    gg7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    bbb bbbVar = nebVar.O1;
                    bbbVar.G0 = z3;
                    bbbVar.H0 = z2;
                    bbbVar.F0.clear();
                    nebVar.O1.F0.addAll(arrayList);
                    bbb bbbVar2 = nebVar.O1;
                    bbbVar2.l = true;
                    bbbVar2.v0 = h4cVar;
                    ArrayList arrayList2 = nebVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bbb bbbVar3 = (bbb) obj;
                            bbbVar3.E0 = rcbVar;
                            ArrayList arrayList3 = bbbVar3.F0;
                            bbbVar3.G0 = z3;
                            bbbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            bbbVar3.l = true;
                            bbbVar3.v0 = h4cVar;
                        }
                    }
                    nebVar.g(new q8b(nebVar, q8bVar, (byte) 23));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final neb nebVar2 = this.b;
                l6i.b(strArr, strArr, new yjf() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        h4c h4cVar2;
                        long e;
                        final neb nebVar3 = neb.this;
                        int i5 = nebVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final jva jvaVar2 = jvaVar;
                        if (!booleanValue) {
                            jvaVar2.run();
                            return;
                        }
                        tdb tdbVar = nebVar3.F0;
                        if (tdbVar != null && !tdbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final ?? tLMethod = new TLMethod();
                        tLMethod.privacy_rules = new ArrayList<>();
                        tLMethod.noforwards = z2 ^ z5;
                        h4c h4cVar3 = h4cVar;
                        if (h4cVar3 == null) {
                            h4cVar2 = new TLObject();
                        } else {
                            h4cVar2 = h4cVar3;
                        }
                        tLMethod.peer = h4cVar2;
                        if (h4cVar3 != null && !(h4cVar3 instanceof q4c)) {
                            e = nth.m(h4cVar3);
                        } else {
                            e = zhf.h(i5).e();
                        }
                        final long j = e;
                        tLMethod.privacy_rules.addAll(rcbVar.b);
                        tLMethod.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tLMethod.rtmp_stream = z7;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                pm.h3(new mza(neb.this, tLObject, tLMethod, z7, j, z6, jxbVar, jvaVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        neb nebVar = this.b;
        String B = nebVar.B();
        String str = null;
        if (TextUtils.equals(B, nebVar.E())) {
            B = null;
        }
        if (nebVar.j0 == 0) {
            str = B;
        }
        nebVar.e0(str);
        ucg ucgVar = nebVar.Z0;
        if (ucgVar != null) {
            nebVar.X1 = 0.0f;
            ucgVar.b(false, 0.0f);
        }
        nebVar.m0(true);
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        bbb bbbVar = null;
        neb nebVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                bbb bbbVar2 = nebVar.O1;
                if (bbbVar2 != null && !bbbVar2.g && ((!bbbVar2.n || bbbVar2.u) && bbbVar2.c)) {
                    gg7.w1(nebVar.c).S1().w.b(nebVar.O1);
                    nebVar.O1 = null;
                } else {
                    bbbVar = bbbVar2;
                }
                if (bbbVar != null && (bbbVar.o || bbbVar.g || (bbbVar.n && !bbbVar.u))) {
                    nebVar.p(true);
                    return;
                } else {
                    nebVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = nebVar.c;
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null) {
                    bbbVar3.D0 = gg7.w1(i2).q5();
                    nebVar.Z1 = !nebVar.O1.c;
                    nebVar.g(null);
                    nebVar.j();
                    nebVar.k();
                    nebVar.x();
                    bbb bbbVar4 = nebVar.O1;
                    bbbVar4.i(true);
                    bbbVar4.C0 = nebVar.g1.getText();
                    nebVar.O1 = null;
                    nebVar.W(bbbVar4, true);
                    at3 at3Var = gg7.w1(i2).S1().w;
                    if (bbbVar4.c) {
                        at3Var.d(bbbVar4);
                    } else {
                        ArrayList arrayList = at3Var.b;
                        if (!bbbVar4.u) {
                            at3Var.e(bbbVar4);
                            bbbVar4.b = Utilities.b.nextLong();
                            zs3 zs3Var = new zs3(bbbVar4);
                            arrayList.remove(bbbVar4);
                            arrayList.add(0, bbbVar4);
                            at3Var.a(zs3Var);
                        }
                    }
                    nebVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
