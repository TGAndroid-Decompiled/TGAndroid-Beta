package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class t15 implements kv4, t18, a65, re, Continuation, p5a, li2, g93, yw5, t7f, zd1, OnSuccessListener, OnFailureListener, sg9 {
    public final byte a;
    public final Object b;

    public t15(k85 k85Var, ay1 ay1Var) {
        this.a = (byte) 8;
        this.b = k85Var;
    }

    @Override
    public final void H1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final sp6 X0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void Z() {
        float f;
        jm8 jm8Var = (jm8) this.b;
        TextView textView = jm8Var.d1;
        boolean a = jm8Var.j0.a();
        ImageView imageView = jm8Var.a1;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final void a(int i) {
        c25 c25Var = (c25) this.b;
        int M = nm.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - nm.M(8.0f);
        }
        if (M == c25Var.I1) {
            return;
        }
        c25Var.I1 = M;
        ValueAnimator valueAnimator = c25Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!c25Var.q1.isLaidOut()) {
            c25Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(c25Var.H1, M);
        c25Var.J1 = ofInt;
        ofInt.addUpdateListener(new od4(c25Var, (byte) 13));
        c25Var.J1.setDuration(350L);
        c25Var.J1.setInterpolator(i63.h);
        c25Var.J1.start();
    }

    @Override
    public final boolean b(nk4 nk4Var, int i, Bundle bundle) {
        vx2 vx2Var;
        tq tqVar = (tq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ax5) nk4Var.a).b();
                Parcelable parcelable = (Parcelable) ((ax5) nk4Var.a).d();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ax5 ax5Var = (ax5) nk4Var.a;
        ClipData clipData = new ClipData(ax5Var.getDescription(), new ClipData.Item(ax5Var.a()));
        if (i2 >= 31) {
            vx2Var = new ux2(clipData, 2);
        } else {
            wx2 wx2Var = new wx2();
            wx2Var.b = clipData;
            wx2Var.c = (byte) 2;
            vx2Var = wx2Var;
        }
        vx2Var.c(ax5Var.c());
        vx2Var.setExtras(bundle);
        if (cif.j(tqVar, vx2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final i93 createDataSource() {
        return ((g93) ((zd3) this.b).b).createDataSource();
    }

    @Override
    public final boolean f(int i, View view) {
        return ((LanguageSelectActivity) this.b).n0(i, view);
    }

    @Override
    public final void g() {
        um5 um5Var = (um5) this.b;
        float progress = 1.0f - (um5Var.w.getProgress() * 0.143f);
        cg0 cg0Var = um5Var.a;
        cg0Var.setScaleX(progress);
        cg0Var.setScaleY(progress);
        um5Var.invalidate();
    }

    @Override
    public final long get() {
        return ((jm8) ((nk4) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final int k() {
        return yle.u0(yle.U6, ((a45) this.b).K0);
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                ((c66) obj).l(exc);
                return;
            default:
                ((bi6) obj).l(exc);
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        String str;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                ((d66) obj2).a((String) obj);
                return;
            default:
                jx3 jx3Var = (jx3) obj2;
                List<IdentifiedLanguage> list = (List) obj;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (IdentifiedLanguage identifiedLanguage : list) {
                        if (identifiedLanguage != null) {
                            arrayList.add(new b66(identifiedLanguage.a, identifiedLanguage.b));
                        }
                    }
                }
                Collections.sort(arrayList, new b23((byte) 29));
                String str2 = (String) jx3Var.b;
                nbf nbfVar = (nbf) jx3Var.c;
                int i = LocalTranslate.a;
                String str3 = null;
                float f = 0.0f;
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, arrayList.size()); i2++) {
                        b66 b66Var = (b66) arrayList.get(i2);
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(b66Var.a);
                        sb.append(' ');
                        sb.append(String.format(Locale.US, "%.2f", Float.valueOf(b66Var.b)));
                    }
                    if (str2.length() > 40) {
                        str = str2.substring(0, 40) + "…";
                    } else {
                        str = str2;
                    }
                    ug4.b("LocalTranslate: detect [" + ((Object) sb) + "] len=" + str2.length() + " \"" + str.replace('\n', ' ') + "\"");
                    if (!arrayList.isEmpty()) {
                        b66 b66Var2 = (b66) arrayList.get(0);
                        float f2 = b66Var2.b;
                        String str4 = b66Var2.a;
                        if (f2 >= 0.5f) {
                            if (!"und".equals(str4)) {
                                try {
                                    f = b66Var2.b;
                                    str3 = str4;
                                } catch (Exception e) {
                                    e = e;
                                    str3 = str4;
                                    ug4.g(e, true);
                                    nm.h3(new ou(nbfVar, str3, f, (byte) 1));
                                    return;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                nm.h3(new ou(nbfVar, str3, f, (byte) 1));
                return;
        }
    }

    @Override
    public final void q(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                jj5 jj5Var = (jj5) obj;
                lj5 lj5Var = jj5Var.M;
                lj5Var.C0(jj5Var.L);
                if (jj5Var.h == null && !jj5Var.f.e() && jj5Var.b() == 0) {
                    lj5Var.s.e(false, true);
                }
                jj5Var.f();
                return;
            default:
                f42 f42Var = (f42) obj;
                l06 l06Var = (l06) f42Var.r;
                l06Var.F0(f42Var.f - 1);
                if (f42Var.n == null && !((q5a) f42Var.h).e() && f42Var.b() <= 2) {
                    l06Var.s1.e(false, true);
                }
                f42Var.f();
                return;
        }
    }

    @Override
    public final boolean q1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final sp6 t0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        vn2 vn2Var = (vn2) this.b;
        vn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((mn4) ((nn4) vn2Var.d)).c.J().delete();
            return vn2Var.I();
        }
        return task;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                au1 au1Var = (au1) obj;
                switch (au1Var.k1) {
                    case 0:
                        yv1 yv1Var = (yv1) au1Var.l1;
                        yv1Var.getMessagesController().Q(yv1Var.getParentActivity(), yv1Var.e, yv1Var, new md1(au1Var, (byte) 11));
                        return;
                    default:
                        vh2 vh2Var = (vh2) au1Var.l1;
                        vh2Var.getMessagesController().Q(vh2Var.getParentActivity(), vh2Var.n, vh2Var, new md1(au1Var, (byte) 28));
                        return;
                }
            case 13:
                ((tj5) obj).h0(true);
                return;
            case 18:
                l06 l06Var = (l06) obj;
                sp6 sp6Var = l06Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sp6Var.m(); i2++) {
                    arrayList.add(mk7.w1(l06Var.a).b2(Long.valueOf(sp6Var.j(i2))));
                }
                fj5 fj5Var = l06Var.e2;
                if (fj5Var != null) {
                    fj5Var.h(0, arrayList);
                }
                l06Var.dismiss();
                return;
            case 21:
                ((zj8) obj).run();
                return;
            case 23:
                ((m56) obj).a.O1.p();
                return;
            default:
                String str = LaunchActivity.I1;
                nm.g((StringBuilder) obj);
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ((g35) this.b).q1.j(b4gVar);
        return b4g.b;
    }

    public t15(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void d(ArrayList arrayList) {
    }
}
