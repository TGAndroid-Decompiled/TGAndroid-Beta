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
public final class fh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public fh8(w99 w99Var, ul4 ul4Var, fb9 fb9Var) {
        this.a = (byte) 7;
        this.c = w99Var;
        this.b = ul4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((bnc) this.b).a();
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
                ((gh8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((io8) obj).v1 = false;
                ((wn8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                wo8 wo8Var = (wo8) obj;
                wo8Var.C2 = false;
                wo8Var.B2 = 1.0f;
                wo8Var.n2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new lk(this, drawable, (byte) 20));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                ep8 ep8Var = (ep8) obj;
                PremiumPreviewFragment premiumPreviewFragment = ep8Var.n;
                ((bp8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != ep8Var.e) {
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
                    if (qia.o() > 0) {
                        hl.X3(profileStoriesView);
                        hl.e3(new hk8(profileStoriesView, (byte) 18), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                g79 g79Var = (g79) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    g79Var.t0.b(g79Var.A0, false);
                }
                g79Var.setRotationY(0.0f);
                g79Var.B0 = 1.0f;
                return;
            case 6:
                t99 t99Var = (t99) obj;
                my6 my6Var = t99Var.e;
                if (((ValueAnimator) my6Var.h) != null) {
                    ((ra9) my6Var.e).W1 = false;
                    ArrayList arrayList = t99Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof sm5) {
                            ((sm5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((e76) my6Var.f).getClass();
                        fb9.w0(view);
                        ((ra9) my6Var.e).removeView(view);
                        v1f v1fVar = (v1f) my6Var.r;
                        if (v1fVar != null) {
                            v1fVar.d(view);
                        }
                    }
                    ((ra9) my6Var.e).setScrollEnabled(true);
                    ((ra9) my6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = g11.a;
                    int childCount = ((ra9) my6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ra9) my6Var.e).getChildAt(i4);
                        if (childAt2 instanceof sm5) {
                            ((sm5) childAt2).b(false, false);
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
                        if (view2 instanceof sm5) {
                            ((sm5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    u99 u99Var = t99Var.d;
                    if (u99Var != null) {
                        u99Var.E();
                    }
                    v1f v1fVar2 = (v1f) my6Var.r;
                    if (v1fVar2 != null) {
                        v1fVar2.a();
                    }
                    ((SparseArray) my6Var.s).clear();
                    my6Var.h = null;
                    return;
                }
                return;
            case 7:
                ul4 ul4Var = (ul4) obj2;
                ul4Var.setAlpha(1.0f);
                fb9.w0(ul4Var);
                w99 w99Var = (w99) obj;
                w99Var.c.remove(ul4Var);
                w99Var.a.removeView(ul4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                w99 w99Var2 = (w99) ((w32) obj).d;
                w99Var2.g.remove((AnimatorSet) obj2);
                if (w99Var2.g.isEmpty()) {
                    w99Var2.b.clear();
                    w99Var2.d = true;
                    w99Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                nk9 nk9Var = (nk9) obj;
                nk9Var.F = false;
                nk9Var.w.setAlpha(1.0f);
                nk9Var.w.p2.setVisibility(0);
                nk9Var.y.s(hl.M(22.0f));
                nk9Var.y.setAlpha(255);
                ha2 ha2Var = nk9Var.s;
                ha2Var.e = true;
                ha2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                so9 so9Var = (so9) obj;
                so9Var.b = true;
                so9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                xi3 xi3Var = (xi3) obj;
                if (xi3Var.h != null) {
                    xi3Var.h = null;
                    xi3Var.n.e();
                    ((ej3) obj2).onTransitionAnimationEnd(true, false);
                    xi3Var.e = 1.0f;
                    xi3Var.g();
                    xi3Var.d(false);
                    return;
                }
                return;
            case 12:
                zb1 zb1Var = (zb1) obj;
                ((gt9) obj2).setDraw(true);
                if (zb1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zb1Var.getParent()).removeView(zb1Var);
                    return;
                }
                return;
            case 13:
                ng8 ng8Var = (ng8) obj2;
                if (ng8Var != null) {
                    ng8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                hl.d3(new q0a(this, (byte) 2));
                return;
            case 14:
                ((u4a) obj2).run();
                f5a f5aVar = (f5a) obj;
                u3a u3aVar = f5aVar.Y0;
                if (u3aVar != null) {
                    u3aVar.dismiss();
                    f5aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                s6a s6aVar = (s6a) obj;
                s6aVar.removeView((bf5) obj2);
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                ((t6a) s6aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                uba ubaVar = (uba) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ubaVar.B);
                } catch (Exception unused) {
                }
                yaa yaaVar = ubaVar.C;
                if (yaaVar != null) {
                    hl.r(yaaVar);
                    return;
                }
                return;
            case 17:
                q7b q7bVar = (q7b) obj;
                q7bVar.b = 0.0f;
                q7bVar.invalidate();
                ((oy9) obj2).invalidate();
                return;
            case 18:
                s6a s6aVar2 = (s6a) obj;
                s6aVar2.removeView((bf5) obj2);
                s6aVar2.h.clear();
                s6aVar2.b = null;
                s6aVar2.c = false;
                rdb rdbVar = (rdb) s6aVar2.n;
                rdbVar.b.setAllowDrawCursor(true);
                gdb gdbVar = rdbVar.h;
                if (gdbVar != null) {
                    gdbVar.run();
                }
                if (rdbVar.M) {
                    rdbVar.fullScroll(130);
                    rdbVar.M = false;
                    return;
                }
                return;
            case 19:
                hjb hjbVar = (hjb) obj;
                hjbVar.b.remove((gjb) obj2);
                hjbVar.i();
                return;
            case 20:
                agc agcVar = (agc) obj;
                agcVar.removeView((bf5) obj2);
                agcVar.e = null;
                agcVar.a = null;
                agcVar.b = false;
                UsersSelectActivity usersSelectActivity = agcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((bnc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                noc nocVar = (noc) obj;
                nocVar.f0.setScaleX(1.15f);
                nocVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nocVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = hl.M(10.0f);
                marginLayoutParams.rightMargin = hl.M(10.0f);
                nocVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((hrc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((hrc) obj).removeView((grc) obj2);
                return;
            default:
                ((l6d) obj2).a.d(1.0f);
                h6d.e((View) obj);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((bnc) this.b).b();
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
