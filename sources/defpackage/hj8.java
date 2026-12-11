package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class hj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public hj8(ce9 ce9Var, ao4 ao4Var, kf9 kf9Var) {
        this.a = (byte) 8;
        this.c = ce9Var;
        this.b = ao4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((jrc) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                wf8 wf8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = wf8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                wf8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = wf8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = wf8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                wf8Var.h = true;
                wf8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                wf8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(wf8Var, wf8Var.F, 0.0f, 1.0f));
                wf8Var.s.setDuration(250L);
                wf8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                wf8Var.s.addListener(new uf8(wf8Var, (byte) 0));
                wf8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(r63.g);
                photoViewer.B2.addListener(new j48(this, (byte) 11));
                photoViewer.B2.start();
                return;
            case 1:
                ((nl8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 2:
                ((os8) obj).r1 = false;
                ((cs8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 3:
                bt8 bt8Var = (bt8) obj;
                bt8Var.y2 = false;
                bt8Var.x2 = 1.0f;
                bt8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new el(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 4:
                jt8 jt8Var = (jt8) obj;
                PremiumPreviewFragment premiumPreviewFragment = jt8Var.n;
                ((gt8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != jt8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (uma.o() > 0) {
                        am.Z3(profileStoriesView);
                        am.g3(new ok8(profileStoriesView, (byte) 29), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 6:
                qb9 qb9Var = (qb9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    qb9Var.t0.b(qb9Var.A0, false);
                }
                qb9Var.setRotationY(0.0f);
                qb9Var.B0 = 1.0f;
                return;
            case 7:
                zd9 zd9Var = (zd9) obj;
                n17 n17Var = zd9Var.e;
                if (((ValueAnimator) n17Var.g) != null) {
                    ((ye9) n17Var.e).W1 = false;
                    ArrayList arrayList = zd9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof bq5) {
                            ((bq5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((pa6) n17Var.f).getClass();
                        kf9.w0(view);
                        ((ye9) n17Var.e).removeView(view);
                        k6f k6fVar = (k6f) n17Var.i;
                        if (k6fVar != null) {
                            k6fVar.d(view);
                        }
                    }
                    ((ye9) n17Var.e).setScrollEnabled(true);
                    ((ye9) n17Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((ye9) n17Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ye9) n17Var.e).getChildAt(i4);
                        if (childAt2 instanceof bq5) {
                            ((bq5) childAt2).b(false, false);
                        }
                        childAt2.setTranslationY(0.0f);
                    }
                    ArrayList arrayList2 = (ArrayList) obj2;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        View view2 = (View) obj4;
                        if (view2 instanceof bq5) {
                            ((bq5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ae9 ae9Var = zd9Var.d;
                    if (ae9Var != null) {
                        ae9Var.E();
                    }
                    k6f k6fVar2 = (k6f) n17Var.i;
                    if (k6fVar2 != null) {
                        k6fVar2.a();
                    }
                    ((SparseArray) n17Var.j).clear();
                    n17Var.g = null;
                    return;
                }
                return;
            case 8:
                ao4 ao4Var = (ao4) obj2;
                ao4Var.setAlpha(1.0f);
                kf9.w0(ao4Var);
                ce9 ce9Var = (ce9) obj;
                ce9Var.c.remove(ao4Var);
                ce9Var.a.removeView(ao4Var);
                return;
            case 9:
                super.onAnimationEnd(animator);
                ce9 ce9Var2 = (ce9) ((e52) obj).d;
                ce9Var2.g.remove((AnimatorSet) obj2);
                if (ce9Var2.g.isEmpty()) {
                    ce9Var2.b.clear();
                    ce9Var2.d = true;
                    ce9Var2.a.invalidate();
                    return;
                }
                return;
            case 10:
                ko9 ko9Var = (ko9) obj;
                ko9Var.F = false;
                ko9Var.w.setAlpha(1.0f);
                ko9Var.w.p2.setVisibility(0);
                ko9Var.y.s(am.M(22.0f));
                ko9Var.y.setAlpha(255);
                wb2 wb2Var = ko9Var.s;
                wb2Var.e = true;
                wb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 11:
                qs9 qs9Var = (qs9) obj;
                qs9Var.b = true;
                qs9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 12:
                sk3 sk3Var = (sk3) obj;
                if (sk3Var.h != null) {
                    sk3Var.h = null;
                    sk3Var.n.e();
                    ((zk3) obj2).onTransitionAnimationEnd(true, false);
                    sk3Var.e = 1.0f;
                    sk3Var.g();
                    sk3Var.d(false);
                    return;
                }
                return;
            case 13:
                hd1 hd1Var = (hd1) obj;
                ((ex9) obj2).setDraw(true);
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    return;
                }
                return;
            case 14:
                vk8 vk8Var = (vk8) obj2;
                if (vk8Var != null) {
                    vk8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                am.f3(new mw9(this, (byte) 14));
                return;
            case 15:
                ((t8a) obj2).run();
                e9a e9aVar = (e9a) obj;
                t7a t7aVar = e9aVar.Y0;
                if (t7aVar != null) {
                    t7aVar.dismiss();
                    e9aVar.Y0 = null;
                    return;
                }
                return;
            case 16:
                raa raaVar = (raa) obj;
                raaVar.removeView((li5) obj2);
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                ((saa) raaVar.n).b.setAllowDrawCursor(true);
                return;
            case 17:
                sfa sfaVar = (sfa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(sfaVar.C);
                } catch (Exception unused) {
                }
                nx9 nx9Var = sfaVar.D;
                if (nx9Var != null) {
                    am.r(nx9Var);
                    return;
                }
                return;
            case 18:
                ccb ccbVar = (ccb) obj;
                ccbVar.b = 0.0f;
                ccbVar.invalidate();
                ((l2a) obj2).invalidate();
                return;
            case 19:
                raa raaVar2 = (raa) obj;
                raaVar2.removeView((li5) obj2);
                raaVar2.h.clear();
                raaVar2.b = null;
                raaVar2.c = false;
                bib bibVar = (bib) raaVar2.n;
                bibVar.b.setAllowDrawCursor(true);
                qhb qhbVar = bibVar.h;
                if (qhbVar != null) {
                    qhbVar.run();
                }
                if (bibVar.M) {
                    bibVar.fullScroll(130);
                    bibVar.M = false;
                    return;
                }
                return;
            case 20:
                tnb tnbVar = (tnb) obj;
                tnbVar.b.remove((snb) obj2);
                tnbVar.i();
                return;
            case 21:
                jkc jkcVar = (jkc) obj;
                jkcVar.removeView((li5) obj2);
                jkcVar.e = null;
                jkcVar.a = null;
                jkcVar.b = false;
                UsersSelectActivity usersSelectActivity = jkcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 22:
                ((jrc) obj2).c();
                return;
            case 23:
                ((Runnable) obj2).run();
                vsc vscVar = (vsc) obj;
                vscVar.f0.setScaleX(1.15f);
                vscVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vscVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = am.M(10.0f);
                marginLayoutParams.rightMargin = am.M(10.0f);
                vscVar.f0.setVisibility(8);
                return;
            case 24:
                TextView textView = ((nvc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 25:
                ((nvc) obj).removeView((mvc) obj2);
                return;
            default:
                vad vadVar = (vad) obj2;
                vadVar.a.d(1.0f);
                rad.e((View) obj, vadVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 22:
                ((jrc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public hj8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public hj8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
