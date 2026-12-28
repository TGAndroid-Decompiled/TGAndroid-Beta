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
public final class e98 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public e98(pe9 pe9Var, kp4 kp4Var, vf9 vf9Var) {
        this.a = (byte) 10;
        this.c = pe9Var;
        this.b = kp4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((agf) this.b).a();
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
                fva fvaVar = (fva) obj;
                fvaVar.setVisibility(8);
                fvaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                sg8 sg8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = sg8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                sg8Var.f = z;
                imageReceiver.d0(bitmap);
                imageReceiver.m0(0, 0, false);
                AnimatorSet animatorSet = sg8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = sg8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                sg8Var.h = true;
                sg8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                sg8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(sg8Var, sg8Var.I, 0.0f, 1.0f));
                sg8Var.s.setDuration(250L);
                sg8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                sg8Var.s.addListener(new qg8(sg8Var, (byte) 0));
                sg8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(h63.g);
                photoViewer.E2.addListener(new gx7(this, (byte) 15));
                photoViewer.E2.start();
                return;
            case 2:
                ((hm8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((lt8) obj).u1 = false;
                ((ys8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                xt8 xt8Var = (xt8) obj;
                xt8Var.B2 = false;
                xt8Var.A2 = 1.0f;
                xt8Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new rl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                fu8 fu8Var = (fu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = fu8Var.n;
                ((du8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != fu8Var.e) {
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
                    if (fna.o() > 0) {
                        nm.c4(profileStoriesView);
                        nm.i3(new qy8(profileStoriesView, (byte) 10), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                hc9 hc9Var = (hc9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hc9Var.w0.b(hc9Var.D0, false);
                }
                hc9Var.setRotationY(0.0f);
                hc9Var.E0 = 1.0f;
                return;
            case 8:
                qd9 qd9Var = (qd9) obj2;
                qd9Var.setLayerType(0, null);
                ((rd9) obj).d.removeView(qd9Var);
                return;
            case 9:
                me9 me9Var = (me9) obj;
                m27 m27Var = me9Var.e;
                if (((ValueAnimator) m27Var.g) != null) {
                    ((kf9) m27Var.e).Z1 = false;
                    ArrayList arrayList = me9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof cr5) {
                            ((cr5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((tb6) m27Var.f).getClass();
                        vf9.w0(view);
                        ((kf9) m27Var.e).removeView(view);
                        awh awhVar = (awh) m27Var.i;
                        if (awhVar != null) {
                            awhVar.d(view);
                        }
                    }
                    ((kf9) m27Var.e).setScrollEnabled(true);
                    ((kf9) m27Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = y21.a;
                    int childCount = ((kf9) m27Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((kf9) m27Var.e).getChildAt(i4);
                        if (childAt2 instanceof cr5) {
                            ((cr5) childAt2).b(false, false);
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
                        if (view2 instanceof cr5) {
                            ((cr5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ne9 ne9Var = me9Var.d;
                    if (ne9Var != null) {
                        ne9Var.E();
                    }
                    awh awhVar2 = (awh) m27Var.i;
                    if (awhVar2 != null) {
                        awhVar2.a();
                    }
                    ((SparseArray) m27Var.j).clear();
                    m27Var.g = null;
                    return;
                }
                return;
            case 10:
                kp4 kp4Var = (kp4) obj2;
                kp4Var.setAlpha(1.0f);
                vf9.w0(kp4Var);
                pe9 pe9Var = (pe9) obj;
                pe9Var.c.remove(kp4Var);
                pe9Var.a.removeView(kp4Var);
                return;
            case 11:
                super.onAnimationEnd(animator);
                pe9 pe9Var2 = (pe9) ((y42) obj).d;
                pe9Var2.g.remove((AnimatorSet) obj2);
                if (pe9Var2.g.isEmpty()) {
                    pe9Var2.b.clear();
                    pe9Var2.d = true;
                    pe9Var2.a.invalidate();
                    return;
                }
                return;
            case 12:
                xo9 xo9Var = (xo9) obj;
                xo9Var.I = false;
                xo9Var.w.setAlpha(1.0f);
                xo9Var.w.s2.setVisibility(0);
                xo9Var.y.s(nm.M(22.0f));
                xo9Var.y.setAlpha(255);
                tb2 tb2Var = xo9Var.s;
                tb2Var.e = true;
                tb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 13:
                bt9 bt9Var = (bt9) obj;
                bt9Var.b = true;
                bt9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 14:
                tl3 tl3Var = (tl3) obj;
                if (tl3Var.h != null) {
                    tl3Var.h = null;
                    tl3Var.n.e();
                    ((am3) obj2).onTransitionAnimationEnd(true, false);
                    tl3Var.e = 1.0f;
                    tl3Var.g();
                    tl3Var.d(false);
                    return;
                }
                return;
            case 15:
                md1 md1Var = (md1) obj;
                ((by9) obj2).setDraw(true);
                if (md1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) md1Var.getParent()).removeView(md1Var);
                    return;
                }
                return;
            case 16:
                ol8 ol8Var = (ol8) obj2;
                if (ol8Var != null) {
                    ol8Var.a.t0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                nm.h3(new vm9(this, (byte) 26));
                return;
            case 17:
                ((l9a) obj2).run();
                v9a v9aVar = (v9a) obj;
                l8a l8aVar = v9aVar.b1;
                if (l8aVar != null) {
                    l8aVar.dismiss();
                    v9aVar.b1 = null;
                    return;
                }
                return;
            case 18:
                dba dbaVar = (dba) obj;
                dbaVar.removeView((pj5) obj2);
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                ((eba) dbaVar.n).b.setAllowDrawCursor(true);
                return;
            case 19:
                dga dgaVar = (dga) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(dgaVar.C);
                } catch (Exception unused) {
                }
                mda mdaVar = dgaVar.D;
                if (mdaVar != null) {
                    nm.r(mdaVar);
                    return;
                }
                return;
            case 20:
                wbb wbbVar = (wbb) obj;
                wbbVar.b = 0.0f;
                wbbVar.invalidate();
                ((b3a) obj2).invalidate();
                return;
            case 21:
                dba dbaVar2 = (dba) obj;
                dbaVar2.removeView((pj5) obj2);
                dbaVar2.h.clear();
                dbaVar2.b = null;
                dbaVar2.c = false;
                zhb zhbVar = (zhb) dbaVar2.n;
                zhbVar.b.setAllowDrawCursor(true);
                ohb ohbVar = zhbVar.h;
                if (ohbVar != null) {
                    ohbVar.run();
                }
                if (zhbVar.P) {
                    zhbVar.fullScroll(130);
                    zhbVar.P = false;
                    return;
                }
                return;
            case 22:
                onb onbVar = (onb) obj;
                onbVar.b.remove((nnb) obj2);
                onbVar.i();
                return;
            case 23:
                p7f p7fVar = (p7f) obj;
                p7fVar.removeView((pj5) obj2);
                p7fVar.e = null;
                p7fVar.a = null;
                p7fVar.b = false;
                UsersSelectActivity usersSelectActivity = p7fVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 24:
                ((agf) obj2).c();
                return;
            case 25:
                ((Runnable) obj2).run();
                lhf lhfVar = (lhf) obj;
                lhfVar.i0.setScaleX(1.15f);
                lhfVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lhfVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = nm.M(10.0f);
                marginLayoutParams.rightMargin = nm.M(10.0f);
                lhfVar.i0.setVisibility(8);
                return;
            case 26:
                TextView textView = ((gkf) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 27:
                ((gkf) obj).removeView((fkf) obj2);
                return;
            default:
                rzf rzfVar = (rzf) obj2;
                rzfVar.a.d(1.0f);
                nzf.e((View) obj, rzfVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fva) obj).setVisibility(0);
                return;
            case 24:
                ((agf) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public e98(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public e98(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
