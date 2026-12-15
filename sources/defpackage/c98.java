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
public final class c98 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public c98(kf9 kf9Var, ro4 ro4Var, sg9 sg9Var) {
        this.a = (byte) 9;
        this.c = kf9Var;
        this.b = ro4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((otc) this.b).a();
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
                vwa vwaVar = (vwa) obj;
                vwaVar.setVisibility(8);
                vwaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                dh8 dh8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = dh8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                dh8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = dh8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = dh8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                dh8Var.h = true;
                dh8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                dh8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(dh8Var, dh8Var.F, 0.0f, 1.0f));
                dh8Var.s.setDuration(250L);
                dh8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                dh8Var.s.addListener(new bh8(dh8Var, (byte) 0));
                dh8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(f73.g);
                photoViewer.B2.addListener(new e48(this, (byte) 12));
                photoViewer.B2.start();
                return;
            case 2:
                ((tm8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((ut8) obj).r1 = false;
                ((it8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                hu8 hu8Var = (hu8) obj;
                hu8Var.y2 = false;
                hu8Var.x2 = 1.0f;
                hu8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                pu8 pu8Var = (pu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = pu8Var.n;
                ((mu8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != pu8Var.e) {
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
                    if (joa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new j49(profileStoriesView, (byte) 2), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                xc9 xc9Var = (xc9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    xc9Var.t0.b(xc9Var.A0, false);
                }
                xc9Var.setRotationY(0.0f);
                xc9Var.B0 = 1.0f;
                return;
            case 8:
                hf9 hf9Var = (hf9) obj;
                n27 n27Var = hf9Var.e;
                if (((ValueAnimator) n27Var.g) != null) {
                    ((gg9) n27Var.e).W1 = false;
                    ArrayList arrayList = hf9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof br5) {
                            ((br5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((qb6) n27Var.f).getClass();
                        sg9.w0(view);
                        ((gg9) n27Var.e).removeView(view);
                        w8f w8fVar = (w8f) n27Var.i;
                        if (w8fVar != null) {
                            w8fVar.d(view);
                        }
                    }
                    ((gg9) n27Var.e).setScrollEnabled(true);
                    ((gg9) n27Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((gg9) n27Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((gg9) n27Var.e).getChildAt(i4);
                        if (childAt2 instanceof br5) {
                            ((br5) childAt2).b(false, false);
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
                        if (view2 instanceof br5) {
                            ((br5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    if9 if9Var = hf9Var.d;
                    if (if9Var != null) {
                        if9Var.E();
                    }
                    w8f w8fVar2 = (w8f) n27Var.i;
                    if (w8fVar2 != null) {
                        w8fVar2.a();
                    }
                    ((SparseArray) n27Var.j).clear();
                    n27Var.g = null;
                    return;
                }
                return;
            case 9:
                ro4 ro4Var = (ro4) obj2;
                ro4Var.setAlpha(1.0f);
                sg9.w0(ro4Var);
                kf9 kf9Var = (kf9) obj;
                kf9Var.c.remove(ro4Var);
                kf9Var.a.removeView(ro4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                kf9 kf9Var2 = (kf9) ((e52) obj).d;
                kf9Var2.g.remove((AnimatorSet) obj2);
                if (kf9Var2.g.isEmpty()) {
                    kf9Var2.b.clear();
                    kf9Var2.d = true;
                    kf9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                wp9 wp9Var = (wp9) obj;
                wp9Var.F = false;
                wp9Var.w.setAlpha(1.0f);
                wp9Var.w.p2.setVisibility(0);
                wp9Var.y.s(bm.M(22.0f));
                wp9Var.y.setAlpha(255);
                ac2 ac2Var = wp9Var.s;
                ac2Var.e = true;
                ac2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                bu9 bu9Var = (bu9) obj;
                bu9Var.b = true;
                bu9Var.f = null;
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
                ((qy9) obj2).setDraw(true);
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 15:
                bm8 bm8Var = (bm8) obj2;
                if (bm8Var != null) {
                    bm8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.f3(new du9(this, (byte) 18));
                return;
            case 16:
                ((daa) obj2).run();
                paa paaVar = (paa) obj;
                d9a d9aVar = paaVar.Y0;
                if (d9aVar != null) {
                    d9aVar.dismiss();
                    paaVar.Y0 = null;
                    return;
                }
                return;
            case 17:
                bca bcaVar = (bca) obj;
                bcaVar.removeView((lj5) obj2);
                bcaVar.h.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                ((cca) bcaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                dha dhaVar = (dha) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(dhaVar.C);
                } catch (Exception unused) {
                }
                wy9 wy9Var = dhaVar.D;
                if (wy9Var != null) {
                    bm.r(wy9Var);
                    return;
                }
                return;
            case 19:
                vdb vdbVar = (vdb) obj;
                vdbVar.b = 0.0f;
                vdbVar.invalidate();
                ((x3a) obj2).invalidate();
                return;
            case 20:
                bca bcaVar2 = (bca) obj;
                bcaVar2.removeView((lj5) obj2);
                bcaVar2.h.clear();
                bcaVar2.b = null;
                bcaVar2.c = false;
                akb akbVar = (akb) bcaVar2.n;
                akbVar.b.setAllowDrawCursor(true);
                ojb ojbVar = akbVar.h;
                if (ojbVar != null) {
                    ojbVar.run();
                }
                if (akbVar.M) {
                    akbVar.fullScroll(130);
                    akbVar.M = false;
                    return;
                }
                return;
            case 21:
                rpb rpbVar = (rpb) obj;
                rpbVar.b.remove((qpb) obj2);
                rpbVar.i();
                return;
            case 22:
                omc omcVar = (omc) obj;
                omcVar.removeView((lj5) obj2);
                omcVar.e = null;
                omcVar.a = null;
                omcVar.b = false;
                UsersSelectActivity usersSelectActivity = omcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((otc) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                avc avcVar = (avc) obj;
                avcVar.f0.setScaleX(1.15f);
                avcVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) avcVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                avcVar.f0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((txc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((txc) obj).removeView((sxc) obj2);
                return;
            default:
                cdd cddVar = (cdd) obj2;
                cddVar.a.d(1.0f);
                ycd.e((View) obj, cddVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vwa) obj).setVisibility(0);
                return;
            case 23:
                ((otc) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public c98(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public c98(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
