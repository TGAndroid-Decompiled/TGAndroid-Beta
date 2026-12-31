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
public final class dz4 implements ws4, lx7, g35, te, Continuation, rz9, yg2, r73, ot5, yff, kd1, OnSuccessListener, OnFailureListener, hb9 {
    public final byte a;
    public final Object b;

    public dz4(p55 p55Var, zw1 zw1Var) {
        this.a = (byte) 8;
        this.b = p55Var;
    }

    @Override
    public final bm6 V() {
        byte b = this.a;
        return null;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ((q05) this.b).q1.j(qbgVar);
        return qbg.b;
    }

    @Override
    public final void a(int i) {
        nz4 nz4Var = (nz4) this.b;
        int M = pm.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - pm.M(8.0f);
        }
        if (M == nz4Var.I1) {
            return;
        }
        nz4Var.I1 = M;
        ValueAnimator valueAnimator = nz4Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!nz4Var.q1.isLaidOut()) {
            nz4Var.D0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(nz4Var.H1, M);
        nz4Var.J1 = ofInt;
        ofInt.addUpdateListener(new nb4(nz4Var, (byte) 13));
        nz4Var.J1.setDuration(350L);
        nz4Var.J1.setInterpolator(t43.h);
        nz4Var.J1.start();
    }

    @Override
    public final boolean b(lh3 lh3Var, int i, Bundle bundle) {
        gw2 gw2Var;
        vq vqVar = (vq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((qt5) lh3Var.b).b();
                Parcelable parcelable = (Parcelable) ((qt5) lh3Var.b).d();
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
        qt5 qt5Var = (qt5) lh3Var.b;
        ClipData clipData = new ClipData(qt5Var.getDescription(), new ClipData.Item(qt5Var.a()));
        if (i2 >= 31) {
            gw2Var = new fw2(clipData, 2);
        } else {
            hw2 hw2Var = new hw2();
            hw2Var.b = clipData;
            hw2Var.c = (byte) 2;
            gw2Var = hw2Var;
        }
        gw2Var.c(qt5Var.c());
        gw2Var.setExtras(bundle);
        if (fqf.j(vqVar, gw2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final t73 createDataSource() {
        return ((r73) ((tq9) this.b).b).createDataSource();
    }

    @Override
    public final boolean f(int i, View view) {
        return ((LanguageSelectActivity) this.b).m0(i, view);
    }

    @Override
    public final void g() {
        qj5 qj5Var = (qj5) this.b;
        float progress = 1.0f - (qj5Var.w.getProgress() * 0.143f);
        wf0 wf0Var = qj5Var.a;
        wf0Var.setScaleX(progress);
        wf0Var.setScaleY(progress);
        qj5Var.invalidate();
    }

    @Override
    public final long mo25get() {
        return ((oh8) ((b93) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final int h() {
        return ave.u0(ave.U6, ((i15) this.b).K0);
    }

    @Override
    public final boolean k1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final bm6 o0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                ((r26) obj).m(exc);
                return;
            default:
                ((ne6) obj).m(exc);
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
                ((s26) obj2).a((String) obj);
                return;
            default:
                sv3 sv3Var = (sv3) obj2;
                List<IdentifiedLanguage> list = (List) obj;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (IdentifiedLanguage identifiedLanguage : list) {
                        if (identifiedLanguage != null) {
                            arrayList.add(new q26(identifiedLanguage.a, identifiedLanguage.b));
                        }
                    }
                }
                Collections.sort(arrayList, new m03((byte) 29));
                String str2 = (String) sv3Var.b;
                rjf rjfVar = (rjf) sv3Var.c;
                int i = LocalTranslate.a;
                String str3 = null;
                float f = 0.0f;
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, arrayList.size()); i2++) {
                        q26 q26Var = (q26) arrayList.get(i2);
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(q26Var.a);
                        sb.append(' ');
                        sb.append(String.format(Locale.US, "%.2f", Float.valueOf(q26Var.b)));
                    }
                    if (str2.length() > 40) {
                        str = str2.substring(0, 40) + "…";
                    } else {
                        str = str2;
                    }
                    qe4.b("LocalTranslate: detect [" + ((Object) sb) + "] len=" + str2.length() + " \"" + str.replace('\n', ' ') + "\"");
                    if (!arrayList.isEmpty()) {
                        q26 q26Var2 = (q26) arrayList.get(0);
                        float f2 = q26Var2.b;
                        String str4 = q26Var2.a;
                        if (f2 >= 0.5f) {
                            if (!"und".equals(str4)) {
                                try {
                                    f = q26Var2.b;
                                    str3 = str4;
                                } catch (Exception e) {
                                    e = e;
                                    str3 = str4;
                                    qe4.g(e, true);
                                    pm.h3(new pu(rjfVar, str3, f, (byte) 1));
                                    return;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                pm.h3(new pu(rjfVar, str3, f, (byte) 1));
                return;
        }
    }

    @Override
    public final void p() {
        float f;
        oh8 oh8Var = (oh8) this.b;
        TextView textView = oh8Var.d1;
        boolean a = oh8Var.j0.a();
        ImageView imageView = oh8Var.a1;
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
    public final void p1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ct1 ct1Var = (ct1) obj;
                switch (ct1Var.k1) {
                    case 0:
                        wu1 wu1Var = (wu1) ct1Var.l1;
                        wu1Var.getMessagesController().Q(wu1Var.getParentActivity(), wu1Var.e, wu1Var, new xc1(ct1Var, (byte) 11));
                        return;
                    default:
                        ig2 ig2Var = (ig2) ct1Var.l1;
                        ig2Var.getMessagesController().Q(ig2Var.getParentActivity(), ig2Var.n, ig2Var, new xc1(ct1Var, (byte) 28));
                        return;
                }
            case 13:
                ((ug5) obj).e0(true);
                return;
            case 18:
                zw5 zw5Var = (zw5) obj;
                bm6 bm6Var = zw5Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                    arrayList.add(gg7.w1(zw5Var.a).b2(Long.valueOf(bm6Var.j(i2))));
                }
                gg5 gg5Var = zw5Var.e2;
                if (gg5Var != null) {
                    gg5Var.g(0, arrayList);
                }
                zw5Var.dismiss();
                return;
            case 21:
                ((ef8) obj).run();
                return;
            case 23:
                ((b26) obj).a.O1.p();
                return;
            default:
                String str = LaunchActivity.I1;
                pm.g((StringBuilder) obj);
                return;
        }
    }

    @Override
    public final void r(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                kg5 kg5Var = (kg5) obj;
                mg5 mg5Var = kg5Var.M;
                mg5Var.B0(kg5Var.L);
                if (kg5Var.h == null && !kg5Var.f.e() && kg5Var.b() == 0) {
                    mg5Var.s.e(false, true);
                }
                kg5Var.f();
                return;
            default:
                b32 b32Var = (b32) obj;
                zw5 zw5Var = (zw5) b32Var.r;
                zw5Var.E0(b32Var.f - 1);
                if (b32Var.n == null && !((sz9) b32Var.h).e() && b32Var.b() <= 2) {
                    zw5Var.s1.e(false, true);
                }
                b32Var.f();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        hm2 hm2Var = (hm2) this.b;
        hm2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((zk4) ((al4) hm2Var.d)).c.N().delete();
            return hm2Var.K();
        }
        return task;
    }

    public dz4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void d(ArrayList arrayList) {
    }
}
