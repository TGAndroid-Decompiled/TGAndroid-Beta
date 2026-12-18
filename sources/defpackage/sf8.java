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
public final class sf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public sf8(fm9 fm9Var, js4 js4Var, nn9 nn9Var) {
        this.a = (byte) 9;
        this.c = fm9Var;
        this.b = js4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((w3d) this.b).a();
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
                r4b r4bVar = (r4b) obj;
                r4bVar.setVisibility(8);
                r4bVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                tn8 tn8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = tn8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                tn8Var.f = z;
                imageReceiver.e0(bitmap);
                imageReceiver.n0(0, 0, false);
                AnimatorSet animatorSet = tn8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = tn8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                tn8Var.h = true;
                tn8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                tn8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(tn8Var, tn8Var.I, 0.0f, 1.0f));
                tn8Var.s.setDuration(250L);
                tn8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                tn8Var.s.addListener(new rn8(tn8Var, (byte) 0));
                tn8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(i83.g);
                photoViewer.E2.addListener(new ra8(this, (byte) 12));
                photoViewer.E2.start();
                return;
            case 2:
                ((jt8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((m09) obj).u1 = false;
                ((zz8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                z09 z09Var = (z09) obj;
                z09Var.B2 = false;
                z09Var.A2 = 1.0f;
                z09Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new gl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                i19 i19Var = (i19) obj;
                PremiumPreviewFragment premiumPreviewFragment = i19Var.n;
                ((f19) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != i19Var.e) {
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
                    if (hwa.o() > 0) {
                        cm.Z3(profileStoriesView);
                        cm.g3(new bb9(profileStoriesView, (byte) 2), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                tj9 tj9Var = (tj9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    tj9Var.w0.b(tj9Var.D0, false);
                }
                tj9Var.setRotationY(0.0f);
                tj9Var.E0 = 1.0f;
                return;
            case 8:
                cm9 cm9Var = (cm9) obj;
                f87 f87Var = cm9Var.e;
                if (((ValueAnimator) f87Var.g) != null) {
                    ((bn9) f87Var.e).Z1 = false;
                    ArrayList arrayList = cm9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof tv5) {
                            ((tv5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((ug6) f87Var.f).getClass();
                        nn9.w0(view);
                        ((bn9) f87Var.e).removeView(view);
                        ojf ojfVar = (ojf) f87Var.i;
                        if (ojfVar != null) {
                            ojfVar.d(view);
                        }
                    }
                    ((bn9) f87Var.e).setScrollEnabled(true);
                    ((bn9) f87Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = g31.a;
                    int childCount = ((bn9) f87Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((bn9) f87Var.e).getChildAt(i4);
                        if (childAt2 instanceof tv5) {
                            ((tv5) childAt2).b(false, false);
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
                        if (view2 instanceof tv5) {
                            ((tv5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    dm9 dm9Var = cm9Var.d;
                    if (dm9Var != null) {
                        dm9Var.E();
                    }
                    ojf ojfVar2 = (ojf) f87Var.i;
                    if (ojfVar2 != null) {
                        ojfVar2.a();
                    }
                    ((SparseArray) f87Var.j).clear();
                    f87Var.g = null;
                    return;
                }
                return;
            case 9:
                js4 js4Var = (js4) obj2;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                fm9 fm9Var = (fm9) obj;
                fm9Var.c.remove(js4Var);
                fm9Var.a.removeView(js4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                fm9 fm9Var2 = (fm9) ((g62) obj).d;
                fm9Var2.g.remove((AnimatorSet) obj2);
                if (fm9Var2.g.isEmpty()) {
                    fm9Var2.b.clear();
                    fm9Var2.d = true;
                    fm9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                tw9 tw9Var = (tw9) obj;
                tw9Var.I = false;
                tw9Var.w.setAlpha(1.0f);
                tw9Var.w.s2.setVisibility(0);
                tw9Var.y.s(cm.M(22.0f));
                tw9Var.y.setAlpha(255);
                dd2 dd2Var = tw9Var.s;
                dd2Var.e = true;
                dd2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                z0a z0aVar = (z0a) obj;
                z0aVar.b = true;
                z0aVar.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                tn3 tn3Var = (tn3) obj;
                if (tn3Var.h != null) {
                    tn3Var.h = null;
                    tn3Var.n.e();
                    ((ao3) obj2).onTransitionAnimationEnd(true, false);
                    tn3Var.e = 1.0f;
                    tn3Var.g();
                    tn3Var.d(false);
                    return;
                }
                return;
            case 14:
                be1 be1Var = (be1) obj;
                ((d6a) obj2).setDraw(true);
                if (be1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) be1Var.getParent()).removeView(be1Var);
                    return;
                }
                return;
            case 15:
                qs8 qs8Var = (qs8) obj2;
                if (qs8Var != null) {
                    qs8Var.a.u0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                cm.f3(new w0a(this, (byte) 19));
                return;
            case 16:
                ((yha) obj2).run();
                iia iiaVar = (iia) obj;
                xga xgaVar = iiaVar.b1;
                if (xgaVar != null) {
                    xgaVar.dismiss();
                    iiaVar.b1 = null;
                    return;
                }
                return;
            case 17:
                uja ujaVar = (uja) obj;
                ujaVar.removeView((eo5) obj2);
                ujaVar.h.clear();
                ujaVar.b = null;
                ujaVar.c = false;
                ((vja) ujaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                xoa xoaVar = (xoa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(xoaVar.C);
                } catch (Exception unused) {
                }
                gka gkaVar = xoaVar.D;
                if (gkaVar != null) {
                    cm.r(gkaVar);
                    return;
                }
                return;
            case 19:
                nlb nlbVar = (nlb) obj;
                nlbVar.b = 0.0f;
                nlbVar.invalidate();
                ((nba) obj2).invalidate();
                return;
            case 20:
                uja ujaVar2 = (uja) obj;
                ujaVar2.removeView((eo5) obj2);
                ujaVar2.h.clear();
                ujaVar2.b = null;
                ujaVar2.c = false;
                rrb rrbVar = (rrb) ujaVar2.n;
                rrbVar.b.setAllowDrawCursor(true);
                frb frbVar = rrbVar.h;
                if (frbVar != null) {
                    frbVar.run();
                }
                if (rrbVar.P) {
                    rrbVar.fullScroll(130);
                    rrbVar.P = false;
                    return;
                }
                return;
            case 21:
                qxb qxbVar = (qxb) obj;
                qxbVar.b.remove((pxb) obj2);
                qxbVar.i();
                return;
            case 22:
                kvc kvcVar = (kvc) obj;
                kvcVar.removeView((eo5) obj2);
                kvcVar.e = null;
                kvcVar.a = null;
                kvcVar.b = false;
                UsersSelectActivity usersSelectActivity = kvcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((w3d) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                i5d i5dVar = (i5d) obj;
                i5dVar.i0.setScaleX(1.15f);
                i5dVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i5dVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = cm.M(10.0f);
                marginLayoutParams.rightMargin = cm.M(10.0f);
                i5dVar.i0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((c8d) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((c8d) obj).removeView((b8d) obj2);
                return;
            default:
                nnd nndVar = (nnd) obj2;
                nndVar.a.d(1.0f);
                jnd.e((View) obj, nndVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((r4b) obj).setVisibility(0);
                return;
            case 23:
                ((w3d) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public sf8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sf8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
