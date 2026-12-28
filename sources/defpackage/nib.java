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
import org.telegram.tgnet.TLRPC;
public final class nib implements CameraView.CameraViewDelegate, re, y9f, igb, c08, j1g, lhb {
    public final byte a;
    public final xjb b;

    public nib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void a(lk4 lk4Var) {
        kgb kgbVar;
        wu6 wu6Var;
        if (lk4Var != null && (kgbVar = this.b.O1) != null && (wu6Var = kgbVar.a1) != null) {
            lk4Var.c(new mk4(wu6Var));
        }
    }

    @Override
    public final void b(float f) {
        xjb xjbVar = this.b;
        cjb cjbVar = xjbVar.F0;
        if (cjbVar != null) {
            xjbVar.X1 = f;
            cjbVar.setZoom(f);
        }
        xjbVar.j0(true);
    }

    @Override
    public final void c(final aib aibVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final p5c p5cVar, final int i, oeb oebVar, final ghb ghbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = aibVar.b;
                xjb xjbVar = this.b;
                if (xjbVar.O1 != null) {
                    xjbVar.b1.x(5, true);
                    xjbVar.O1.E0 = aibVar;
                    int i3 = xjbVar.c;
                    int i4 = fb1.b;
                    SerializedData serializedData = new SerializedData(true);
                    fb1.c(serializedData, aibVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    fb1.c(serializedData2, aibVar);
                    gj7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    kgb kgbVar = xjbVar.O1;
                    kgbVar.G0 = z3;
                    kgbVar.H0 = z2;
                    kgbVar.F0.clear();
                    xjbVar.O1.F0.addAll(arrayList);
                    kgb kgbVar2 = xjbVar.O1;
                    kgbVar2.l = true;
                    kgbVar2.v0 = p5cVar;
                    ArrayList arrayList2 = xjbVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            kgb kgbVar3 = (kgb) obj;
                            kgbVar3.E0 = aibVar;
                            ArrayList arrayList3 = kgbVar3.F0;
                            kgbVar3.G0 = z3;
                            kgbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            kgbVar3.l = true;
                            kgbVar3.v0 = p5cVar;
                        }
                    }
                    xjbVar.g(new oeb(xjbVar, oebVar, (byte) 18));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final xjb xjbVar2 = this.b;
                nuh.b(strArr, strArr, new d8f() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        p5c p5cVar2;
                        long e;
                        final xjb xjbVar3 = xjb.this;
                        int i5 = xjbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ghb ghbVar2 = ghbVar;
                        if (!booleanValue) {
                            ghbVar2.run();
                            return;
                        }
                        cjb cjbVar = xjbVar3.F0;
                        if (cjbVar != null && !cjbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final ?? tLMethod = new TLMethod();
                        tLMethod.privacy_rules = new ArrayList<>();
                        tLMethod.noforwards = z2 ^ z5;
                        p5c p5cVar3 = p5cVar;
                        if (p5cVar3 == null) {
                            p5cVar2 = new TLObject();
                        } else {
                            p5cVar2 = p5cVar3;
                        }
                        tLMethod.peer = p5cVar2;
                        if (p5cVar3 != null && !(p5cVar3 instanceof y5c)) {
                            e = fj3.m(p5cVar3);
                        } else {
                            e = b6f.h(i5).e();
                        }
                        final long j = e;
                        tLMethod.privacy_rules.addAll(aibVar.b);
                        tLMethod.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tLMethod.rtmp_stream = z7;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                nm.h3(new r4b(xjb.this, tLObject, tLMethod, z7, j, z6, tL_error, ghbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        xjb xjbVar = this.b;
        String B = xjbVar.B();
        String str = null;
        if (TextUtils.equals(B, xjbVar.E())) {
            B = null;
        }
        if (xjbVar.j0 == 0) {
            str = B;
        }
        xjbVar.e0(str);
        k1g k1gVar = xjbVar.Z0;
        if (k1gVar != null) {
            xjbVar.X1 = 0.0f;
            k1gVar.b(false, 0.0f);
        }
        xjbVar.m0(true);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        int i = J0.a;
        xjb xjbVar = this.b;
        xjbVar.c0 = i;
        xjbVar.d0 = J0.b;
        xjbVar.e0 = J0.c;
        xjbVar.f0 = J0.d;
        xjbVar.n.requestLayout();
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kgb kgbVar = null;
        xjb xjbVar = this.b;
        switch (b) {
            case 1:
                xjbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xjbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                kgb kgbVar2 = xjbVar.O1;
                if (kgbVar2 != null && !kgbVar2.g && ((!kgbVar2.n || kgbVar2.u) && kgbVar2.c)) {
                    gj7.w1(xjbVar.c).S1().w.b(xjbVar.O1);
                    xjbVar.O1 = null;
                } else {
                    kgbVar = kgbVar2;
                }
                if (kgbVar != null && (kgbVar.o || kgbVar.g || (kgbVar.n && !kgbVar.u))) {
                    xjbVar.p(true);
                    return;
                } else {
                    xjbVar.J(0, true);
                    return;
                }
            case 3:
                xjbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xjbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xjbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 6:
                xjbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    xjbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = xjbVar.c;
                kgb kgbVar3 = xjbVar.O1;
                if (kgbVar3 != null) {
                    kgbVar3.D0 = gj7.w1(i2).s5();
                    xjbVar.Z1 = !xjbVar.O1.c;
                    xjbVar.g(null);
                    xjbVar.j();
                    xjbVar.k();
                    xjbVar.x();
                    kgb kgbVar4 = xjbVar.O1;
                    kgbVar4.i(true);
                    kgbVar4.C0 = xjbVar.g1.getText();
                    xjbVar.O1 = null;
                    xjbVar.W(kgbVar4, true);
                    pu3 pu3Var = gj7.w1(i2).S1().w;
                    if (kgbVar4.c) {
                        pu3Var.d(kgbVar4);
                    } else {
                        ArrayList arrayList = pu3Var.b;
                        if (!kgbVar4.u) {
                            pu3Var.e(kgbVar4);
                            kgbVar4.b = Utilities.b.nextLong();
                            ou3 ou3Var = new ou3(kgbVar4);
                            arrayList.remove(kgbVar4);
                            arrayList.add(0, kgbVar4);
                            pu3Var.a(ou3Var);
                        }
                    }
                    xjbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
