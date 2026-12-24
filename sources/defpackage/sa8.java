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
public final class sa8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public sa8(fh9 fh9Var, po4 po4Var, ni9 ni9Var) {
        this.a = (byte) 9;
        this.c = fh9Var;
        this.b = po4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((vwc) this.b).a();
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
                uya uyaVar = (uya) obj;
                uyaVar.setVisibility(8);
                uyaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                si8 si8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = si8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                si8Var.f = z;
                imageReceiver.d0(bitmap);
                imageReceiver.m0(0, 0, false);
                AnimatorSet animatorSet = si8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = si8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                si8Var.h = true;
                si8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                si8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(si8Var, si8Var.F, 0.0f, 1.0f));
                si8Var.s.setDuration(250L);
                si8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                si8Var.s.addListener(new qi8(si8Var, (byte) 0));
                si8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(a73.g);
                photoViewer.B2.addListener(new t58(this, (byte) 12));
                photoViewer.B2.start();
                return;
            case 2:
                ((jo8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((lv8) obj).r1 = false;
                ((yu8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                yv8 yv8Var = (yv8) obj;
                yv8Var.y2 = false;
                yv8Var.x2 = 1.0f;
                yv8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                hw8 hw8Var = (hw8) obj;
                PremiumPreviewFragment premiumPreviewFragment = hw8Var.n;
                ((ew8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != hw8Var.e) {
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
                    if (hqa.o() > 0) {
                        bm.b4(profileStoriesView);
                        bm.h3(new j69(profileStoriesView, (byte) 0), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                te9 te9Var = (te9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    te9Var.t0.b(te9Var.A0, false);
                }
                te9Var.setRotationY(0.0f);
                te9Var.B0 = 1.0f;
                return;
            case 8:
                ch9 ch9Var = (ch9) obj;
                q37 q37Var = ch9Var.e;
                if (((ValueAnimator) q37Var.g) != null) {
                    ((bi9) q37Var.e).W1 = false;
                    ArrayList arrayList = ch9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof mr5) {
                            ((mr5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((cc6) q37Var.f).getClass();
                        ni9.w0(view);
                        ((bi9) q37Var.e).removeView(view);
                        ybf ybfVar = (ybf) q37Var.i;
                        if (ybfVar != null) {
                            ybfVar.d(view);
                        }
                    }
                    ((bi9) q37Var.e).setScrollEnabled(true);
                    ((bi9) q37Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = l21.a;
                    int childCount = ((bi9) q37Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((bi9) q37Var.e).getChildAt(i4);
                        if (childAt2 instanceof mr5) {
                            ((mr5) childAt2).b(false, false);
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
                        if (view2 instanceof mr5) {
                            ((mr5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    dh9 dh9Var = ch9Var.d;
                    if (dh9Var != null) {
                        dh9Var.E();
                    }
                    ybf ybfVar2 = (ybf) q37Var.i;
                    if (ybfVar2 != null) {
                        ybfVar2.a();
                    }
                    ((SparseArray) q37Var.j).clear();
                    q37Var.g = null;
                    return;
                }
                return;
            case 9:
                po4 po4Var = (po4) obj2;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                fh9 fh9Var = (fh9) obj;
                fh9Var.c.remove(po4Var);
                fh9Var.a.removeView(po4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                fh9 fh9Var2 = (fh9) ((y42) obj).d;
                fh9Var2.g.remove((AnimatorSet) obj2);
                if (fh9Var2.g.isEmpty()) {
                    fh9Var2.b.clear();
                    fh9Var2.d = true;
                    fh9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                sr9 sr9Var = (sr9) obj;
                sr9Var.F = false;
                sr9Var.w.setAlpha(1.0f);
                sr9Var.w.p2.setVisibility(0);
                sr9Var.y.s(bm.M(22.0f));
                sr9Var.y.setAlpha(255);
                zb2 zb2Var = sr9Var.s;
                zb2Var.e = true;
                zb2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                wv9 wv9Var = (wv9) obj;
                wv9Var.b = true;
                wv9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                fl3 fl3Var = (fl3) obj;
                if (fl3Var.h != null) {
                    fl3Var.h = null;
                    fl3Var.n.e();
                    ((ml3) obj2).onTransitionAnimationEnd(true, false);
                    fl3Var.e = 1.0f;
                    fl3Var.g();
                    fl3Var.d(false);
                    return;
                }
                return;
            case 14:
                hd1 hd1Var = (hd1) obj;
                ((k0a) obj2).setDraw(true);
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    return;
                }
                return;
            case 15:
                rn8 rn8Var = (rn8) obj2;
                if (rn8Var != null) {
                    rn8Var.a.t0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.g3(new gx9(this, (byte) 16));
                return;
            case 16:
                ((yba) obj2).run();
                jca jcaVar = (jca) obj;
                yaa yaaVar = jcaVar.Y0;
                if (yaaVar != null) {
                    yaaVar.dismiss();
                    jcaVar.Y0 = null;
                    return;
                }
                return;
            case 17:
                wda wdaVar = (wda) obj;
                wdaVar.removeView((wj5) obj2);
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ((xda) wdaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                zia ziaVar = (zia) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ziaVar.C);
                } catch (Exception unused) {
                }
                ay9 ay9Var = ziaVar.D;
                if (ay9Var != null) {
                    bm.r(ay9Var);
                    return;
                }
                return;
            case 19:
                qfb qfbVar = (qfb) obj;
                qfbVar.b = 0.0f;
                qfbVar.invalidate();
                ((r5a) obj2).invalidate();
                return;
            case 20:
                wda wdaVar2 = (wda) obj;
                wdaVar2.removeView((wj5) obj2);
                wdaVar2.h.clear();
                wdaVar2.b = null;
                wdaVar2.c = false;
                ylb ylbVar = (ylb) wdaVar2.n;
                ylbVar.b.setAllowDrawCursor(true);
                mlb mlbVar = ylbVar.h;
                if (mlbVar != null) {
                    mlbVar.run();
                }
                if (ylbVar.M) {
                    ylbVar.fullScroll(130);
                    ylbVar.M = false;
                    return;
                }
                return;
            case 21:
                xrb xrbVar = (xrb) obj;
                xrbVar.b.remove((wrb) obj2);
                xrbVar.i();
                return;
            case 22:
                opc opcVar = (opc) obj;
                opcVar.removeView((wj5) obj2);
                opcVar.e = null;
                opcVar.a = null;
                opcVar.b = false;
                UsersSelectActivity usersSelectActivity = opcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((vwc) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                hyc hycVar = (hyc) obj;
                hycVar.f0.setScaleX(1.15f);
                hycVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hycVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                hycVar.f0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((a1d) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((a1d) obj).removeView((z0d) obj2);
                return;
            default:
                mgd mgdVar = (mgd) obj2;
                mgdVar.a.d(1.0f);
                igd.e((View) obj, mgdVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uya) obj).setVisibility(0);
                return;
            case 23:
                ((vwc) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public sa8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sa8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
