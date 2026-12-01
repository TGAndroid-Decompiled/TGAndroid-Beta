package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.UsersSelectActivity;
public final class chc extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public zf5 d;
    public zf5 e;
    public final UsersSelectActivity f;

    public chc(UsersSelectActivity usersSelectActivity, Context context) {
        super(context);
        this.f = usersSelectActivity;
        this.c = new ArrayList();
    }

    public final void a(zf5 zf5Var, boolean z) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.Q.add(zf5Var);
        long uid = zf5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x++;
        }
        usersSelectActivity.P.k(uid, zf5Var);
        l7 l7Var = usersSelectActivity.c;
        l7Var.t(false, TextUtils.isEmpty(l7Var.getText()));
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a = animatorSet2;
            animatorSet2.addListener(new neb(this, (byte) 16));
            this.a.setDuration(150L);
            this.d = zf5Var;
            ArrayList arrayList = this.c;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.ALPHA, 0.0f, 1.0f));
        }
        addView(zf5Var);
    }

    public final void b(zf5 zf5Var) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.w = true;
        long uid = zf5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x--;
        }
        usersSelectActivity.P.l(uid);
        usersSelectActivity.Q.remove(zf5Var);
        zf5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new gi8((Object) this, (Object) zf5Var, (byte) 20));
        this.a.setDuration(150L);
        this.e = zf5Var;
        ArrayList arrayList = this.c;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(this.e, View.SCALE_X, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, View.SCALE_Y, 1.0f, 0.01f));
        arrayList.add(ObjectAnimator.ofFloat(this.e, View.ALPHA, 1.0f, 0.0f));
        requestLayout();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Property property;
        Property property2;
        ArrayList arrayList;
        int D;
        int i3;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(26.0f);
        int M2 = gl.M(10.0f);
        int M3 = gl.M(10.0f);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            property = View.TRANSLATION_Y;
            property2 = View.TRANSLATION_X;
            arrayList = this.c;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof zf5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
                if (childAt != this.e && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = jm9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = jm9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = gl.M(13.0f) + i5;
                if (!this.b) {
                    zf5 zf5Var = this.e;
                    if (childAt == zf5Var) {
                        childAt.setTranslationX(gl.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (zf5Var != null) {
                        float f = M4;
                        if (childAt.getTranslationX() != f) {
                            i3 = 1;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, property2, f));
                        } else {
                            i3 = 1;
                        }
                        float f2 = M2;
                        if (childAt.getTranslationY() != f2) {
                            float[] fArr = new float[i3];
                            fArr[0] = f2;
                            arrayList.add(ObjectAnimator.ofFloat(childAt, property, fArr));
                        }
                    } else {
                        childAt.setTranslationX(M4);
                        childAt.setTranslationY(M2);
                    }
                }
                if (childAt != this.e) {
                    i5 = jm9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = jm9.v(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
        }
        if (gl.P1()) {
            D = gl.M(372.0f) / 3;
        } else {
            Point point = gl.q;
            D = vo8.D(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < D) {
            M2 += gl.M(40.0f);
            i5 = 0;
        }
        if (M - i6 < D) {
            M3 += gl.M(40.0f);
        }
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.c.measure(View.MeasureSpec.makeMeasureSpec(M - i5, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
        if (!this.b) {
            int M5 = gl.M(42.0f) + M3;
            int M6 = gl.M(16.0f) + i5;
            usersSelectActivity.S = M2;
            if (this.a != null) {
                int M7 = gl.M(42.0f) + M2;
                if (usersSelectActivity.E != M7) {
                    arrayList.add(ObjectAnimator.ofInt(usersSelectActivity, "containerHeight", M7));
                }
                float f3 = M6;
                if (usersSelectActivity.c.getTranslationX() != f3) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, property2, f3));
                }
                float translationY = usersSelectActivity.c.getTranslationY();
                float f4 = usersSelectActivity.S;
                if (translationY != f4) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, property, f4));
                }
                usersSelectActivity.c.setAllowDrawCursor(false);
                this.a.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                usersSelectActivity.E = M5;
                usersSelectActivity.c.setTranslationX(M6);
                usersSelectActivity.c.setTranslationY(usersSelectActivity.S);
            }
        } else if (this.a != null && !usersSelectActivity.w && this.e == null) {
            l7 l7Var = usersSelectActivity.c;
            l7Var.bringPointIntoView(l7Var.getSelectionStart());
        }
        setMeasuredDimension(size, usersSelectActivity.E);
    }
}
