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
public final class j68 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public j68(wa9 wa9Var, zm4 zm4Var, cc9 cc9Var) {
        this.a = (byte) 10;
        this.c = wa9Var;
        this.b = zm4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((bsf) this.b).a();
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
                iqa iqaVar = (iqa) obj;
                iqaVar.setVisibility(8);
                iqaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                pd8 pd8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = pd8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                pd8Var.f = z;
                imageReceiver.d0(bitmap);
                imageReceiver.m0(0, 0, false);
                AnimatorSet animatorSet = pd8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = pd8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                pd8Var.h = true;
                pd8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                pd8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(pd8Var, pd8Var.I, 0.0f, 1.0f));
                pd8Var.s.setDuration(250L);
                pd8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                pd8Var.s.addListener(new nd8(pd8Var, (byte) 0));
                pd8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(t43.g);
                photoViewer.E2.addListener(new eu7(this, (byte) 15));
                photoViewer.E2.start();
                return;
            case 2:
                ((fj8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((gq8) obj).u1 = false;
                ((tp8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                sq8 sq8Var = (sq8) obj;
                sq8Var.B2 = false;
                sq8Var.A2 = 1.0f;
                sq8Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new tl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                zq8 zq8Var = (zq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = zq8Var.n;
                ((xq8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != zq8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.w0;
                    if (oia.o() > 0) {
                        pm.c4(profileStoriesView);
                        pm.i3(new nv8(profileStoriesView, (byte) 9), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                o89 o89Var = (o89) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    o89Var.w0.b(o89Var.D0, false);
                }
                o89Var.setRotationY(0.0f);
                o89Var.E0 = 1.0f;
                return;
            case 8:
                x99 x99Var = (x99) obj2;
                x99Var.setLayerType(0, null);
                ((y99) obj).d.removeView(x99Var);
                return;
            case 9:
                ta9 ta9Var = (ta9) obj;
                vz6 vz6Var = ta9Var.e;
                if (((ValueAnimator) vz6Var.g) != null) {
                    ((rb9) vz6Var.e).Z1 = false;
                    ArrayList arrayList = ta9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof yn5) {
                            ((yn5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((l86) vz6Var.f).getClass();
                        cc9.w0(view);
                        ((rb9) vz6Var.e).removeView(view);
                        s7i s7iVar = (s7i) vz6Var.i;
                        if (s7iVar != null) {
                            s7iVar.d(view);
                        }
                    }
                    ((rb9) vz6Var.e).setScrollEnabled(true);
                    ((rb9) vz6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = n21.a;
                    int childCount = ((rb9) vz6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((rb9) vz6Var.e).getChildAt(i4);
                        if (childAt2 instanceof yn5) {
                            ((yn5) childAt2).b(false, false);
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
                        if (view2 instanceof yn5) {
                            ((yn5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ua9 ua9Var = ta9Var.d;
                    if (ua9Var != null) {
                        ua9Var.E();
                    }
                    s7i s7iVar2 = (s7i) vz6Var.i;
                    if (s7iVar2 != null) {
                        s7iVar2.a();
                    }
                    ((SparseArray) vz6Var.j).clear();
                    vz6Var.g = null;
                    return;
                }
                return;
            case 10:
                zm4 zm4Var = (zm4) obj2;
                zm4Var.setAlpha(1.0f);
                cc9.w0(zm4Var);
                wa9 wa9Var = (wa9) obj;
                wa9Var.c.remove(zm4Var);
                wa9Var.a.removeView(zm4Var);
                return;
            case 11:
                super.onAnimationEnd(animator);
                wa9 wa9Var2 = (wa9) ((v32) obj).d;
                wa9Var2.g.remove((AnimatorSet) obj2);
                if (wa9Var2.g.isEmpty()) {
                    wa9Var2.b.clear();
                    wa9Var2.d = true;
                    wa9Var2.a.invalidate();
                    return;
                }
                return;
            case 12:
                zk9 zk9Var = (zk9) obj;
                zk9Var.I = false;
                zk9Var.w.setAlpha(1.0f);
                zk9Var.w.s2.setVisibility(0);
                zk9Var.y.s(pm.M(22.0f));
                zk9Var.y.setAlpha(255);
                ma2 ma2Var = zk9Var.s;
                ma2Var.e = true;
                ma2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 13:
                bp9 bp9Var = (bp9) obj;
                bp9Var.b = true;
                bp9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 14:
                ek3 ek3Var = (ek3) obj;
                if (ek3Var.h != null) {
                    ek3Var.h = null;
                    ek3Var.n.e();
                    ((lk3) obj2).onTransitionAnimationEnd(true, false);
                    ek3Var.e = 1.0f;
                    ek3Var.g();
                    ek3Var.d(false);
                    return;
                }
                return;
            case 15:
                yc1 yc1Var = (yc1) obj;
                ((wt9) obj2).setDraw(true);
                if (yc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) yc1Var.getParent()).removeView(yc1Var);
                    return;
                }
                return;
            case 16:
                li8 li8Var = (li8) obj2;
                if (li8Var != null) {
                    li8Var.a.t0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                pm.h3(new jj9(this, (byte) 25));
                return;
            case 17:
                ((g5a) obj2).run();
                q5a q5aVar = (q5a) obj;
                f4a f4aVar = q5aVar.b1;
                if (f4aVar != null) {
                    f4aVar.dismiss();
                    q5aVar.b1 = null;
                    return;
                }
                return;
            case 18:
                x6a x6aVar = (x6a) obj;
                x6aVar.removeView((sg5) obj2);
                x6aVar.h.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                ((y6a) x6aVar.n).b.setAllowDrawCursor(true);
                return;
            case 19:
                pba pbaVar = (pba) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(pbaVar.C);
                } catch (Exception unused) {
                }
                s2a s2aVar = pbaVar.D;
                if (s2aVar != null) {
                    pm.r(s2aVar);
                    return;
                }
                return;
            case 20:
                o6b o6bVar = (o6b) obj;
                o6bVar.b = 0.0f;
                o6bVar.invalidate();
                ((yy9) obj2).invalidate();
                return;
            case 21:
                x6a x6aVar2 = (x6a) obj;
                x6aVar2.removeView((sg5) obj2);
                x6aVar2.h.clear();
                x6aVar2.b = null;
                x6aVar2.c = false;
                qcb qcbVar = (qcb) x6aVar2.n;
                qcbVar.b.setAllowDrawCursor(true);
                ecb ecbVar = qcbVar.h;
                if (ecbVar != null) {
                    ecbVar.run();
                }
                if (qcbVar.P) {
                    qcbVar.fullScroll(130);
                    qcbVar.P = false;
                    return;
                }
                return;
            case 22:
                lib libVar = (lib) obj;
                libVar.b.remove((kib) obj2);
                libVar.i();
                return;
            case 23:
                kjf kjfVar = (kjf) obj;
                kjfVar.removeView((sg5) obj2);
                kjfVar.e = null;
                kjfVar.a = null;
                kjfVar.b = false;
                UsersSelectActivity usersSelectActivity = kjfVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 24:
                ((bsf) obj2).c();
                return;
            case 25:
                ((Runnable) obj2).run();
                mtf mtfVar = (mtf) obj;
                mtfVar.i0.setScaleX(1.15f);
                mtfVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mtfVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = pm.M(10.0f);
                marginLayoutParams.rightMargin = pm.M(10.0f);
                mtfVar.i0.setVisibility(8);
                return;
            case 26:
                TextView textView = ((ewf) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 27:
                ((ewf) obj).removeView((dwf) obj2);
                return;
            default:
                bbg bbgVar = (bbg) obj2;
                bbgVar.a.d(1.0f);
                xag.e((View) obj, bbgVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iqa) obj).setVisibility(0);
                return;
            case 24:
                ((bsf) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public j68(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public j68(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
