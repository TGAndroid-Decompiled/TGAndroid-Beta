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
public final class a98 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public a98(if9 if9Var, ro4 ro4Var, qg9 qg9Var) {
        this.a = (byte) 9;
        this.c = if9Var;
        this.b = ro4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((mtc) this.b).a();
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
                twa twaVar = (twa) obj;
                twaVar.setVisibility(8);
                twaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                bh8 bh8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = bh8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                bh8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = bh8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = bh8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                bh8Var.h = true;
                bh8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                bh8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(bh8Var, bh8Var.F, 0.0f, 1.0f));
                bh8Var.s.setDuration(250L);
                bh8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                bh8Var.s.addListener(new zg8(bh8Var, (byte) 0));
                bh8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(f73.g);
                photoViewer.B2.addListener(new c48(this, (byte) 12));
                photoViewer.B2.start();
                return;
            case 2:
                ((rm8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((st8) obj).r1 = false;
                ((gt8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                fu8 fu8Var = (fu8) obj;
                fu8Var.y2 = false;
                fu8Var.x2 = 1.0f;
                fu8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                nu8 nu8Var = (nu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = nu8Var.n;
                ((ku8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != nu8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (hoa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new j49(profileStoriesView, (byte) 1), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                vc9 vc9Var = (vc9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    vc9Var.t0.b(vc9Var.A0, false);
                }
                vc9Var.setRotationY(0.0f);
                vc9Var.B0 = 1.0f;
                return;
            case 8:
                ff9 ff9Var = (ff9) obj;
                l27 l27Var = ff9Var.e;
                if (((ValueAnimator) l27Var.g) != null) {
                    ((eg9) l27Var.e).W1 = false;
                    ArrayList arrayList = ff9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof zq5) {
                            ((zq5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((ob6) l27Var.f).getClass();
                        qg9.w0(view);
                        ((eg9) l27Var.e).removeView(view);
                        u8f u8fVar = (u8f) l27Var.i;
                        if (u8fVar != null) {
                            u8fVar.d(view);
                        }
                    }
                    ((eg9) l27Var.e).setScrollEnabled(true);
                    ((eg9) l27Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((eg9) l27Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((eg9) l27Var.e).getChildAt(i4);
                        if (childAt2 instanceof zq5) {
                            ((zq5) childAt2).b(false, false);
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
                        if (view2 instanceof zq5) {
                            ((zq5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    gf9 gf9Var = ff9Var.d;
                    if (gf9Var != null) {
                        gf9Var.E();
                    }
                    u8f u8fVar2 = (u8f) l27Var.i;
                    if (u8fVar2 != null) {
                        u8fVar2.a();
                    }
                    ((SparseArray) l27Var.j).clear();
                    l27Var.g = null;
                    return;
                }
                return;
            case 9:
                ro4 ro4Var = (ro4) obj2;
                ro4Var.setAlpha(1.0f);
                qg9.w0(ro4Var);
                if9 if9Var = (if9) obj;
                if9Var.c.remove(ro4Var);
                if9Var.a.removeView(ro4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                if9 if9Var2 = (if9) ((e52) obj).d;
                if9Var2.g.remove((AnimatorSet) obj2);
                if (if9Var2.g.isEmpty()) {
                    if9Var2.b.clear();
                    if9Var2.d = true;
                    if9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                up9 up9Var = (up9) obj;
                up9Var.F = false;
                up9Var.w.setAlpha(1.0f);
                up9Var.w.p2.setVisibility(0);
                up9Var.y.s(bm.M(22.0f));
                up9Var.y.setAlpha(255);
                ac2 ac2Var = up9Var.s;
                ac2Var.e = true;
                ac2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                zt9 zt9Var = (zt9) obj;
                zt9Var.b = true;
                zt9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                gl3 gl3Var = (gl3) obj;
                if (gl3Var.h != null) {
                    gl3Var.h = null;
                    gl3Var.n.e();
                    ((nl3) obj2).onTransitionAnimationEnd(true, false);
                    gl3Var.e = 1.0f;
                    gl3Var.g();
                    gl3Var.d(false);
                    return;
                }
                return;
            case 14:
                kd1 kd1Var = (kd1) obj;
                ((oy9) obj2).setDraw(true);
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 15:
                zl8 zl8Var = (zl8) obj2;
                if (zl8Var != null) {
                    zl8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.f3(new jv9(this, (byte) 17));
                return;
            case 16:
                ((baa) obj2).run();
                naa naaVar = (naa) obj;
                b9a b9aVar = naaVar.Y0;
                if (b9aVar != null) {
                    b9aVar.dismiss();
                    naaVar.Y0 = null;
                    return;
                }
                return;
            case 17:
                zba zbaVar = (zba) obj;
                zbaVar.removeView((jj5) obj2);
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                ((aca) zbaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                bha bhaVar = (bha) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(bhaVar.C);
                } catch (Exception unused) {
                }
                uy9 uy9Var = bhaVar.D;
                if (uy9Var != null) {
                    bm.r(uy9Var);
                    return;
                }
                return;
            case 19:
                tdb tdbVar = (tdb) obj;
                tdbVar.b = 0.0f;
                tdbVar.invalidate();
                ((v3a) obj2).invalidate();
                return;
            case 20:
                zba zbaVar2 = (zba) obj;
                zbaVar2.removeView((jj5) obj2);
                zbaVar2.h.clear();
                zbaVar2.b = null;
                zbaVar2.c = false;
                yjb yjbVar = (yjb) zbaVar2.n;
                yjbVar.b.setAllowDrawCursor(true);
                mjb mjbVar = yjbVar.h;
                if (mjbVar != null) {
                    mjbVar.run();
                }
                if (yjbVar.M) {
                    yjbVar.fullScroll(130);
                    yjbVar.M = false;
                    return;
                }
                return;
            case 21:
                ppb ppbVar = (ppb) obj;
                ppbVar.b.remove((opb) obj2);
                ppbVar.i();
                return;
            case 22:
                lmc lmcVar = (lmc) obj;
                lmcVar.removeView((jj5) obj2);
                lmcVar.e = null;
                lmcVar.a = null;
                lmcVar.b = false;
                UsersSelectActivity usersSelectActivity = lmcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((mtc) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                yuc yucVar = (yuc) obj;
                yucVar.f0.setScaleX(1.15f);
                yucVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yucVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                yucVar.f0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((rxc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((rxc) obj).removeView((qxc) obj2);
                return;
            default:
                add addVar = (add) obj2;
                addVar.a.d(1.0f);
                wcd.e((View) obj, addVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((twa) obj).setVisibility(0);
                return;
            case 23:
                ((mtc) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public a98(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public a98(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
