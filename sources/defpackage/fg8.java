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
public final class fg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public fg8(zm9 zm9Var, nt4 nt4Var, go9 go9Var) {
        this.a = (byte) 9;
        this.c = zm9Var;
        this.b = nt4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((v4d) this.b).a();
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
                p5b p5bVar = (p5b) obj;
                p5bVar.setVisibility(8);
                p5bVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                fo8 fo8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = fo8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                fo8Var.f = z;
                imageReceiver.e0(bitmap);
                imageReceiver.n0(0, 0, false);
                AnimatorSet animatorSet = fo8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = fo8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                fo8Var.h = true;
                fo8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                fo8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fo8Var, fo8Var.I, 0.0f, 1.0f));
                fo8Var.s.setDuration(250L);
                fo8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                fo8Var.s.addListener(new do8(fo8Var, (byte) 0));
                fo8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(k93.g);
                photoViewer.E2.addListener(new a58(this, (byte) 14));
                photoViewer.E2.start();
                return;
            case 2:
                ((vt8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((a19) obj).u1 = false;
                ((n09) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                n19 n19Var = (n19) obj;
                n19Var.B2 = false;
                n19Var.A2 = 1.0f;
                n19Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new gm(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                v19 v19Var = (v19) obj;
                PremiumPreviewFragment premiumPreviewFragment = v19Var.n;
                ((s19) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != v19Var.e) {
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
                    if (xwa.o() > 0) {
                        cn.b4(profileStoriesView);
                        cn.h3(new s69(profileStoriesView, (byte) 9), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                nk9 nk9Var = (nk9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nk9Var.w0.b(nk9Var.D0, false);
                }
                nk9Var.setRotationY(0.0f);
                nk9Var.E0 = 1.0f;
                return;
            case 8:
                wm9 wm9Var = (wm9) obj;
                c97 c97Var = wm9Var.e;
                if (((ValueAnimator) c97Var.g) != null) {
                    ((un9) c97Var.e).Z1 = false;
                    ArrayList arrayList = wm9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof ww5) {
                            ((ww5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((bi6) c97Var.f).getClass();
                        go9.w0(view);
                        ((un9) c97Var.e).removeView(view);
                        tkf tkfVar = (tkf) c97Var.i;
                        if (tkfVar != null) {
                            tkfVar.d(view);
                        }
                    }
                    ((un9) c97Var.e).setScrollEnabled(true);
                    ((un9) c97Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = e41.a;
                    int childCount = ((un9) c97Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((un9) c97Var.e).getChildAt(i4);
                        if (childAt2 instanceof ww5) {
                            ((ww5) childAt2).b(false, false);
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
                        if (view2 instanceof ww5) {
                            ((ww5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    xm9 xm9Var = wm9Var.d;
                    if (xm9Var != null) {
                        xm9Var.E();
                    }
                    tkf tkfVar2 = (tkf) c97Var.i;
                    if (tkfVar2 != null) {
                        tkfVar2.a();
                    }
                    ((SparseArray) c97Var.j).clear();
                    c97Var.g = null;
                    return;
                }
                return;
            case 9:
                nt4 nt4Var = (nt4) obj2;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                zm9 zm9Var = (zm9) obj;
                zm9Var.c.remove(nt4Var);
                zm9Var.a.removeView(nt4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                zm9 zm9Var2 = (zm9) ((b72) obj).d;
                zm9Var2.g.remove((AnimatorSet) obj2);
                if (zm9Var2.g.isEmpty()) {
                    zm9Var2.b.clear();
                    zm9Var2.d = true;
                    zm9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                kx9 kx9Var = (kx9) obj;
                kx9Var.I = false;
                kx9Var.w.setAlpha(1.0f);
                kx9Var.w.s2.setVisibility(0);
                kx9Var.y.s(cn.M(22.0f));
                kx9Var.y.setAlpha(255);
                de2 de2Var = kx9Var.s;
                de2Var.e = true;
                de2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                o1a o1aVar = (o1a) obj;
                o1aVar.b = true;
                o1aVar.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                wo3 wo3Var = (wo3) obj;
                if (wo3Var.h != null) {
                    wo3Var.h = null;
                    wo3Var.n.e();
                    ((dp3) obj2).onTransitionAnimationEnd(true, false);
                    wo3Var.e = 1.0f;
                    wo3Var.g();
                    wo3Var.d(false);
                    return;
                }
                return;
            case 14:
                ze1 ze1Var = (ze1) obj;
                ((r6a) obj2).setDraw(true);
                if (ze1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ze1Var.getParent()).removeView(ze1Var);
                    return;
                }
                return;
            case 15:
                dt8 dt8Var = (dt8) obj2;
                if (dt8Var != null) {
                    dt8Var.a.u0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                cn.g3(new ov9(this, (byte) 25));
                return;
            case 16:
                ((nia) obj2).run();
                xia xiaVar = (xia) obj;
                mha mhaVar = xiaVar.b1;
                if (mhaVar != null) {
                    mhaVar.dismiss();
                    xiaVar.b1 = null;
                    return;
                }
                return;
            case 17:
                mka mkaVar = (mka) obj;
                mkaVar.removeView((hp5) obj2);
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                ((nka) mkaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                opa opaVar = (opa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(opaVar.C);
                } catch (Exception unused) {
                }
                yka ykaVar = opaVar.D;
                if (ykaVar != null) {
                    cn.r(ykaVar);
                    return;
                }
                return;
            case 19:
                mmb mmbVar = (mmb) obj;
                mmbVar.b = 0.0f;
                mmbVar.invalidate();
                ((bca) obj2).invalidate();
                return;
            case 20:
                mka mkaVar2 = (mka) obj;
                mkaVar2.removeView((hp5) obj2);
                mkaVar2.h.clear();
                mkaVar2.b = null;
                mkaVar2.c = false;
                vsb vsbVar = (vsb) mkaVar2.n;
                vsbVar.b.setAllowDrawCursor(true);
                jsb jsbVar = vsbVar.h;
                if (jsbVar != null) {
                    jsbVar.run();
                }
                if (vsbVar.P) {
                    vsbVar.fullScroll(130);
                    vsbVar.P = false;
                    return;
                }
                return;
            case 21:
                myb mybVar = (myb) obj;
                mybVar.b.remove((lyb) obj2);
                mybVar.i();
                return;
            case 22:
                owc owcVar = (owc) obj;
                owcVar.removeView((hp5) obj2);
                owcVar.e = null;
                owcVar.a = null;
                owcVar.b = false;
                UsersSelectActivity usersSelectActivity = owcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((v4d) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                h6d h6dVar = (h6d) obj;
                h6dVar.i0.setScaleX(1.15f);
                h6dVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h6dVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = cn.M(10.0f);
                marginLayoutParams.rightMargin = cn.M(10.0f);
                h6dVar.i0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((c9d) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((c9d) obj).removeView((b9d) obj2);
                return;
            default:
                tod todVar = (tod) obj2;
                todVar.a.d(1.0f);
                ood.e((View) obj, todVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p5b) obj).setVisibility(0);
                return;
            case 23:
                ((v4d) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public fg8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public fg8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
