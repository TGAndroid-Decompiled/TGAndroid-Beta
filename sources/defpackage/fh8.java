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
public final class fh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public fh8(zn9 zn9Var, pt4 pt4Var, gp9 gp9Var) {
        this.a = (byte) 9;
        this.c = zn9Var;
        this.b = pt4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((g6d) this.b).a();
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
                o6b o6bVar = (o6b) obj;
                o6bVar.setVisibility(8);
                o6bVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                fp8 fp8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = fp8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                fp8Var.f = z;
                imageReceiver.e0(bitmap);
                imageReceiver.n0(0, 0, false);
                AnimatorSet animatorSet = fp8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = fp8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                fp8Var.h = true;
                fp8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                fp8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fp8Var, fp8Var.I, 0.0f, 1.0f));
                fp8Var.s.setDuration(250L);
                fp8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                fp8Var.s.addListener(new dp8(fp8Var, (byte) 0));
                fp8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(m93.g);
                photoViewer.E2.addListener(new o58(this, (byte) 14));
                photoViewer.E2.start();
                return;
            case 2:
                ((vu8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((z19) obj).u1 = false;
                ((m19) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                n29 n29Var = (n29) obj;
                n29Var.B2 = false;
                n29Var.A2 = 1.0f;
                n29Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new gm(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                v29 v29Var = (v29) obj;
                PremiumPreviewFragment premiumPreviewFragment = v29Var.n;
                ((s29) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != v29Var.e) {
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
                    if (yxa.o() > 0) {
                        cn.b4(profileStoriesView);
                        cn.h3(new h99(profileStoriesView, (byte) 7), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                nl9 nl9Var = (nl9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nl9Var.w0.b(nl9Var.D0, false);
                }
                nl9Var.setRotationY(0.0f);
                nl9Var.E0 = 1.0f;
                return;
            case 8:
                wn9 wn9Var = (wn9) obj;
                r97 r97Var = wn9Var.e;
                if (((ValueAnimator) r97Var.g) != null) {
                    ((uo9) r97Var.e).Z1 = false;
                    ArrayList arrayList = wn9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof ax5) {
                            ((ax5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((di6) r97Var.f).getClass();
                        gp9.w0(view);
                        ((uo9) r97Var.e).removeView(view);
                        bmf bmfVar = (bmf) r97Var.i;
                        if (bmfVar != null) {
                            bmfVar.d(view);
                        }
                    }
                    ((uo9) r97Var.e).setScrollEnabled(true);
                    ((uo9) r97Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = g41.a;
                    int childCount = ((uo9) r97Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((uo9) r97Var.e).getChildAt(i4);
                        if (childAt2 instanceof ax5) {
                            ((ax5) childAt2).b(false, false);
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
                        if (view2 instanceof ax5) {
                            ((ax5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    xn9 xn9Var = wn9Var.d;
                    if (xn9Var != null) {
                        xn9Var.E();
                    }
                    bmf bmfVar2 = (bmf) r97Var.i;
                    if (bmfVar2 != null) {
                        bmfVar2.a();
                    }
                    ((SparseArray) r97Var.j).clear();
                    r97Var.g = null;
                    return;
                }
                return;
            case 9:
                pt4 pt4Var = (pt4) obj2;
                pt4Var.setAlpha(1.0f);
                gp9.w0(pt4Var);
                zn9 zn9Var = (zn9) obj;
                zn9Var.c.remove(pt4Var);
                zn9Var.a.removeView(pt4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                zn9 zn9Var2 = (zn9) ((d72) obj).d;
                zn9Var2.g.remove((AnimatorSet) obj2);
                if (zn9Var2.g.isEmpty()) {
                    zn9Var2.b.clear();
                    zn9Var2.d = true;
                    zn9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                ly9 ly9Var = (ly9) obj;
                ly9Var.I = false;
                ly9Var.w.setAlpha(1.0f);
                ly9Var.w.s2.setVisibility(0);
                ly9Var.y.s(cn.M(22.0f));
                ly9Var.y.setAlpha(255);
                ee2 ee2Var = ly9Var.s;
                ee2Var.e = true;
                ee2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                p2a p2aVar = (p2a) obj;
                p2aVar.b = true;
                p2aVar.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                yo3 yo3Var = (yo3) obj;
                if (yo3Var.h != null) {
                    yo3Var.h = null;
                    yo3Var.n.e();
                    ((fp3) obj2).onTransitionAnimationEnd(true, false);
                    yo3Var.e = 1.0f;
                    yo3Var.g();
                    yo3Var.d(false);
                    return;
                }
                return;
            case 14:
                bf1 bf1Var = (bf1) obj;
                ((r7a) obj2).setDraw(true);
                if (bf1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bf1Var.getParent()).removeView(bf1Var);
                    return;
                }
                return;
            case 15:
                du8 du8Var = (du8) obj2;
                if (du8Var != null) {
                    du8Var.a.u0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                cn.g3(new hy9(this, (byte) 23));
                return;
            case 16:
                ((nja) obj2).run();
                xja xjaVar = (xja) obj;
                nia niaVar = xjaVar.b1;
                if (niaVar != null) {
                    niaVar.dismiss();
                    xjaVar.b1 = null;
                    return;
                }
                return;
            case 17:
                nla nlaVar = (nla) obj;
                nlaVar.removeView((lp5) obj2);
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ((ola) nlaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                oqa oqaVar = (oqa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(oqaVar.C);
                } catch (Exception unused) {
                }
                aha ahaVar = oqaVar.D;
                if (ahaVar != null) {
                    cn.r(ahaVar);
                    return;
                }
                return;
            case 19:
                lnb lnbVar = (lnb) obj;
                lnbVar.b = 0.0f;
                lnbVar.invalidate();
                ((bda) obj2).invalidate();
                return;
            case 20:
                nla nlaVar2 = (nla) obj;
                nlaVar2.removeView((lp5) obj2);
                nlaVar2.h.clear();
                nlaVar2.b = null;
                nlaVar2.c = false;
                ttb ttbVar = (ttb) nlaVar2.n;
                ttbVar.b.setAllowDrawCursor(true);
                itb itbVar = ttbVar.h;
                if (itbVar != null) {
                    itbVar.run();
                }
                if (ttbVar.P) {
                    ttbVar.fullScroll(130);
                    ttbVar.P = false;
                    return;
                }
                return;
            case 21:
                tzb tzbVar = (tzb) obj;
                tzbVar.b.remove((szb) obj2);
                tzbVar.i();
                return;
            case 22:
                wxc wxcVar = (wxc) obj;
                wxcVar.removeView((lp5) obj2);
                wxcVar.e = null;
                wxcVar.a = null;
                wxcVar.b = false;
                UsersSelectActivity usersSelectActivity = wxcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((g6d) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                r7d r7dVar = (r7d) obj;
                r7dVar.i0.setScaleX(1.15f);
                r7dVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r7dVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = cn.M(10.0f);
                marginLayoutParams.rightMargin = cn.M(10.0f);
                r7dVar.i0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((oad) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((oad) obj).removeView((nad) obj2);
                return;
            default:
                cqd cqdVar = (cqd) obj2;
                cqdVar.a.d(1.0f);
                ypd.e((View) obj, cqdVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((o6b) obj).setVisibility(0);
                return;
            case 23:
                ((g6d) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public fh8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public fh8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
