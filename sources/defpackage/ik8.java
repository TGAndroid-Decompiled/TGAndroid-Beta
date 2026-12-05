package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class ik8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public ik8(yc9 yc9Var, vn4 vn4Var, fe9 fe9Var) {
        this.a = (byte) 7;
        this.c = yc9Var;
        this.b = vn4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((tqc) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((jk8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((mr8) obj).r1 = false;
                ((ar8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                zr8 zr8Var = (zr8) obj;
                zr8Var.y2 = false;
                zr8Var.x2 = 1.0f;
                zr8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new tk(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                hs8 hs8Var = (hs8) obj;
                PremiumPreviewFragment premiumPreviewFragment = hs8Var.n;
                ((es8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != hs8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (tla.o() > 0) {
                        pl.Y3(profileStoriesView);
                        pl.f3(new vj8(profileStoriesView, (byte) 26), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                ka9 ka9Var = (ka9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ka9Var.t0.b(ka9Var.A0, false);
                }
                ka9Var.setRotationY(0.0f);
                ka9Var.B0 = 1.0f;
                return;
            case 6:
                vc9 vc9Var = (vc9) obj;
                p07 p07Var = vc9Var.e;
                if (((ValueAnimator) p07Var.h) != null) {
                    ((td9) p07Var.e).W1 = false;
                    ArrayList arrayList = vc9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof so5) {
                            ((so5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((g96) p07Var.f).getClass();
                        fe9.w0(view);
                        ((td9) p07Var.e).removeView(view);
                        u5f u5fVar = (u5f) p07Var.r;
                        if (u5fVar != null) {
                            u5fVar.d(view);
                        }
                    }
                    ((td9) p07Var.e).setScrollEnabled(true);
                    ((td9) p07Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = e21.a;
                    int childCount = ((td9) p07Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((td9) p07Var.e).getChildAt(i4);
                        if (childAt2 instanceof so5) {
                            ((so5) childAt2).b(false, false);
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
                        if (view2 instanceof so5) {
                            ((so5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    wc9 wc9Var = vc9Var.d;
                    if (wc9Var != null) {
                        wc9Var.E();
                    }
                    u5f u5fVar2 = (u5f) p07Var.r;
                    if (u5fVar2 != null) {
                        u5fVar2.a();
                    }
                    ((SparseArray) p07Var.s).clear();
                    p07Var.h = null;
                    return;
                }
                return;
            case 7:
                vn4 vn4Var = (vn4) obj2;
                vn4Var.setAlpha(1.0f);
                fe9.w0(vn4Var);
                yc9 yc9Var = (yc9) obj;
                yc9Var.c.remove(vn4Var);
                yc9Var.a.removeView(vn4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                yc9 yc9Var2 = (yc9) ((z42) obj).d;
                yc9Var2.g.remove((AnimatorSet) obj2);
                if (yc9Var2.g.isEmpty()) {
                    yc9Var2.b.clear();
                    yc9Var2.d = true;
                    yc9Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                nn9 nn9Var = (nn9) obj;
                nn9Var.F = false;
                nn9Var.w.setAlpha(1.0f);
                nn9Var.w.p2.setVisibility(0);
                nn9Var.y.s(pl.M(22.0f));
                nn9Var.y.setAlpha(255);
                ob2 ob2Var = nn9Var.s;
                ob2Var.e = true;
                ob2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                rr9 rr9Var = (rr9) obj;
                rr9Var.b = true;
                rr9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                jk3 jk3Var = (jk3) obj;
                if (jk3Var.h != null) {
                    jk3Var.h = null;
                    jk3Var.n.e();
                    ((qk3) obj2).onTransitionAnimationEnd(true, false);
                    jk3Var.e = 1.0f;
                    jk3Var.g();
                    jk3Var.d(false);
                    return;
                }
                return;
            case 12:
                xc1 xc1Var = (xc1) obj;
                ((gw9) obj2).setDraw(true);
                if (xc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xc1Var.getParent()).removeView(xc1Var);
                    return;
                }
                return;
            case 13:
                pj8 pj8Var = (pj8) obj2;
                if (pj8Var != null) {
                    pj8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                pl.e3(new ax9(this, (byte) 10));
                return;
            case 14:
                ((v7a) obj2).run();
                g8a g8aVar = (g8a) obj;
                v6a v6aVar = g8aVar.Y0;
                if (v6aVar != null) {
                    v6aVar.dismiss();
                    g8aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                s9a s9aVar = (s9a) obj;
                s9aVar.removeView((ch5) obj2);
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                ((t9a) s9aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                uea ueaVar = (uea) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ueaVar.C);
                } catch (Exception unused) {
                }
                r3a r3aVar = ueaVar.D;
                if (r3aVar != null) {
                    pl.r(r3aVar);
                    return;
                }
                return;
            case 17:
                cbb cbbVar = (cbb) obj;
                cbbVar.b = 0.0f;
                cbbVar.invalidate();
                ((o1a) obj2).invalidate();
                return;
            case 18:
                s9a s9aVar2 = (s9a) obj;
                s9aVar2.removeView((ch5) obj2);
                s9aVar2.h.clear();
                s9aVar2.b = null;
                s9aVar2.c = false;
                chb chbVar = (chb) s9aVar2.n;
                chbVar.b.setAllowDrawCursor(true);
                rgb rgbVar = chbVar.h;
                if (rgbVar != null) {
                    rgbVar.run();
                }
                if (chbVar.M) {
                    chbVar.fullScroll(130);
                    chbVar.M = false;
                    return;
                }
                return;
            case 19:
                tmb tmbVar = (tmb) obj;
                tmbVar.b.remove((smb) obj2);
                tmbVar.i();
                return;
            case 20:
                sjc sjcVar = (sjc) obj;
                sjcVar.removeView((ch5) obj2);
                sjcVar.e = null;
                sjcVar.a = null;
                sjcVar.b = false;
                UsersSelectActivity usersSelectActivity = sjcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 21:
                ((tqc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                esc escVar = (esc) obj;
                escVar.f0.setScaleX(1.15f);
                escVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) escVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = pl.M(10.0f);
                marginLayoutParams.rightMargin = pl.M(10.0f);
                escVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((wuc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((wuc) obj).removeView((vuc) obj2);
                return;
            default:
                ead eadVar = (ead) obj2;
                eadVar.a.d(1.0f);
                aad.e((View) obj, eadVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((tqc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public ik8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ik8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
