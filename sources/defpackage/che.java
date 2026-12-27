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
public final class che extends ViewGroup {
    public AnimatorSet a;
    public boolean b;
    public final ArrayList c;
    public cp5 d;
    public cp5 e;
    public final UsersSelectActivity f;

    public che(UsersSelectActivity usersSelectActivity, Context context) {
        super(context);
        this.f = usersSelectActivity;
        this.c = new ArrayList();
    }

    public final void a(cp5 cp5Var, boolean z) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.T.add(cp5Var);
        long uid = cp5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x++;
        }
        usersSelectActivity.S.k(uid, cp5Var);
        n7 n7Var = usersSelectActivity.c;
        n7Var.u(false, TextUtils.isEmpty(n7Var.getText()));
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.a.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a = animatorSet2;
            animatorSet2.addListener(new wcb(this, (byte) 26));
            this.a.setDuration(150L);
            this.d = cp5Var;
            ArrayList arrayList = this.c;
            arrayList.clear();
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_X, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.SCALE_Y, 0.01f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(this.d, View.ALPHA, 0.0f, 1.0f));
        }
        addView(cp5Var);
    }

    public final void b(cp5 cp5Var) {
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.w = true;
        long uid = cp5Var.getUid();
        if (uid > -9223372036854775801L) {
            usersSelectActivity.x--;
        }
        usersSelectActivity.S.l(uid);
        usersSelectActivity.T.remove(cp5Var);
        cp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            this.a.cancel();
        }
        this.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        animatorSet2.addListener(new ah8((Object) this, (Object) cp5Var, (byte) 22));
        this.a.setDuration(150L);
        this.e = cp5Var;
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
        int E;
        int i3;
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(26.0f);
        int M2 = an.M(10.0f);
        int M3 = an.M(10.0f);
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
            if (childAt instanceof cp5) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
                if (childAt != this.e && childAt.getMeasuredWidth() + i5 > M) {
                    M2 = de9.v(8.0f, childAt.getMeasuredHeight(), M2);
                    i5 = 0;
                }
                if (childAt.getMeasuredWidth() + i6 > M) {
                    M3 = de9.v(8.0f, childAt.getMeasuredHeight(), M3);
                    i6 = 0;
                }
                int M4 = an.M(13.0f) + i5;
                if (!this.b) {
                    cp5 cp5Var = this.e;
                    if (childAt == cp5Var) {
                        childAt.setTranslationX(an.M(13.0f) + i6);
                        childAt.setTranslationY(M3);
                    } else if (cp5Var != null) {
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
                    i5 = de9.v(9.0f, childAt.getMeasuredWidth(), i5);
                }
                i6 = de9.v(9.0f, childAt.getMeasuredWidth(), i6);
            }
            i4++;
        }
        if (an.S1()) {
            E = an.M(372.0f) / 3;
        } else {
            Point point = an.q;
            E = g19.E(158.0f, Math.min(point.x, point.y), 3);
        }
        if (M - i5 < E) {
            M2 += an.M(40.0f);
            i5 = 0;
        }
        if (M - i6 < E) {
            M3 += an.M(40.0f);
        }
        UsersSelectActivity usersSelectActivity = this.f;
        usersSelectActivity.c.measure(View.MeasureSpec.makeMeasureSpec(M - i5, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
        if (!this.b) {
            int M5 = an.M(42.0f) + M3;
            int M6 = an.M(16.0f) + i5;
            usersSelectActivity.V = M2;
            if (this.a != null) {
                int M7 = an.M(42.0f) + M2;
                if (usersSelectActivity.H != M7) {
                    arrayList.add(ObjectAnimator.ofInt(usersSelectActivity, "containerHeight", M7));
                }
                float f3 = M6;
                if (usersSelectActivity.c.getTranslationX() != f3) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, property2, f3));
                }
                float translationY = usersSelectActivity.c.getTranslationY();
                float f4 = usersSelectActivity.V;
                if (translationY != f4) {
                    arrayList.add(ObjectAnimator.ofFloat(usersSelectActivity.c, property, f4));
                }
                usersSelectActivity.c.setAllowDrawCursor(false);
                this.a.playTogether(arrayList);
                this.a.start();
                this.b = true;
            } else {
                usersSelectActivity.H = M5;
                usersSelectActivity.c.setTranslationX(M6);
                usersSelectActivity.c.setTranslationY(usersSelectActivity.V);
            }
        } else if (this.a != null && !usersSelectActivity.w && this.e == null) {
            n7 n7Var = usersSelectActivity.c;
            n7Var.bringPointIntoView(n7Var.getSelectionStart());
        }
        setMeasuredDimension(size, usersSelectActivity.H);
    }
}
