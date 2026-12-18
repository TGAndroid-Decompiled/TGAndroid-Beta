package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public class me8 extends FrameLayout implements r18 {
    public static final int[] m0 = {2131296594, 2131296595, 2131296596, 2131296597, 2131296598, 2131296599, 2131296600, 2131296601, 2131296602, 2131296603, 2131296604, 2131296606};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final x95 L;
    public final jn0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final ei9 Q;
    public final Rect R;
    public ke8 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public j7b a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final b6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final zi7 g0;
    public final FrameLayout h;
    public int h0;
    public k96 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final je8 n;
    public final EditTextBoldCursor r;
    public final he8 s;
    public final gfa w;
    public final TextView x;
    public final TextView y;

    public me8(Context context) {
        super(context);
        int i;
        String M0 = on6.M0(2131743372, null);
        int i2 = 0;
        this.K = 0;
        x95 x95Var = new x95();
        this.L = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.M = jn0Var;
        oo9 oo9Var = new oo9(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new zi7(this, (byte) 6);
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        gfa gfaVar = new gfa(this, context);
        this.w = gfaVar;
        gfaVar.setWillNotDraw(false);
        addView(gfaVar, zdf.c(-1.0f, -1));
        jn0Var.h = new s3d(gfaVar);
        jn0Var.i = gfaVar;
        jn0Var.g = oo9Var;
        ?? imageView = new ImageView(context);
        this.Q = imageView;
        imageView.f(2131624131, 58, 58, null);
        imageView.setAutoRepeat(false);
        addView((View) imageView, zdf.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        gfaVar.addView(frameLayout, zdf.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(cm.o());
        textView.setAlpha(0.0f);
        TextView l = wz8.l(frameLayout, textView, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        gfaVar.addView(l, zdf.e(-2, -2, 17));
        he8 he8Var = new he8(this, context);
        this.s = he8Var;
        frameLayout.addView(he8Var, zdf.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 36.0f);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setGravity(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setCursorColor(-1);
        editTextBoldCursor.setCursorSize(cm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 18));
        editTextBoldCursor.addTextChangedListener(new xr6(this, (byte) 7));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new xd8((byte) 1));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setImageResource(2131232542);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(2131230884);
        frameLayout.addView(imageView2, zdf.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView2.setContentDescription(on6.M0(2131751313, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final me8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                me8 me8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                me8 me8Var2 = this.b;
                switch (b) {
                    case 0:
                        me8Var2.n(false);
                        return;
                    case 1:
                        me8Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = me8Var2.c0;
                        LinkedList linkedList5 = me8Var2.b0;
                        he8 he8Var2 = me8Var2.s;
                        if (me8Var2.j0 && !me8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    me8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) he8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) he8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) he8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            he8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            me8 me8Var3 = me8Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = he8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = he8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            me8Var2 = me8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, he8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, he8Var2.c(i8)));
                                        }
                                        ah0 ah0Var = (ah0) he8Var2.f;
                                        if (ah0Var != null) {
                                            cm.r(ah0Var);
                                            he8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) he8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        he8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) he8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) he8Var2.e).addListener(new ge8(he8Var2, (byte) 1));
                                        ((AnimatorSet) he8Var2.e).start();
                                        ((me8) he8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            me8 me8Var4 = me8Var;
                            if (intValue != 11) {
                                Drawable drawable = me8Var4.a;
                                if (drawable instanceof rt7) {
                                    rt7 rt7Var = (rt7) drawable;
                                    rt7Var.A = null;
                                    rt7Var.A();
                                    float f = rt7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            rt7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        rt7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            me8Var4.a(rt7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new w37(me8Var4, z3, rt7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new ku7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) he8Var2.d).length() == 4) {
                                me8Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(context);
        this.I = imageView3;
        imageView3.setImageResource(2131231197);
        imageView3.setScaleType(scaleType);
        imageView3.setBackgroundResource(2131230884);
        frameLayout.addView(imageView3, zdf.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView3.setContentDescription(on6.M0(2131754877, null));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final me8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                LinkedList linkedList;
                me8 me8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b = r2;
                me8 me8Var2 = this.b;
                switch (b) {
                    case 0:
                        me8Var2.n(false);
                        return;
                    case 1:
                        me8Var2.b();
                        return;
                    default:
                        LinkedList linkedList4 = me8Var2.c0;
                        LinkedList linkedList5 = me8Var2.b0;
                        he8 he8Var2 = me8Var2.s;
                        if (me8Var2.j0 && !me8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    he8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    me8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) he8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) he8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) he8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            he8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            me8 me8Var3 = me8Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = he8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = he8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            me8Var2 = me8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, he8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, he8Var2.c(i8)));
                                        }
                                        ah0 ah0Var = (ah0) he8Var2.f;
                                        if (ah0Var != null) {
                                            cm.r(ah0Var);
                                            he8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) he8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        he8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) he8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) he8Var2.e).addListener(new ge8(he8Var2, (byte) 1));
                                        ((AnimatorSet) he8Var2.e).start();
                                        ((me8) he8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    me8Var = me8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            me8 me8Var4 = me8Var;
                            if (intValue != 11) {
                                Drawable drawable = me8Var4.a;
                                if (drawable instanceof rt7) {
                                    rt7 rt7Var = (rt7) drawable;
                                    rt7Var.A = null;
                                    rt7Var.A();
                                    float f = rt7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            rt7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        rt7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            me8Var4.a(rt7Var);
                                        } else {
                                            LinkedList linkedList6 = linkedList2;
                                            linkedList6.offer(new w37(me8Var4, z3, rt7Var, (byte) 7));
                                            LinkedList linkedList7 = linkedList;
                                            linkedList7.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                Runnable runnable = (Runnable) linkedList6.get(i9);
                                                Boolean bool = (Boolean) linkedList7.get(i9);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) i9));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (int i10 = z; i10 < size; i10++) {
                                                linkedList6.remove((Runnable) arrayList4.get(i10));
                                            }
                                            Collections.sort(arrayList5, new ku7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (int i11 = z; i11 < size2; i11++) {
                                                linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) he8Var2.d).length() == 4) {
                                me8Var4.n(z);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        View view = new View(context);
        this.J = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        gfaVar.addView(frameLayout2, zdf.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, zdf.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, zdf.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cm.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = wz8.l(frameLayout3, textView2, zdf.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, zdf.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            je8 je8Var = new je8(context);
            nkf.b(je8Var, 0.15f, 1.5f);
            je8Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                je8Var.setBackground(f(je8Var));
                int M = cm.M(30.0f);
                je8Var.setForeground(j6c.g0(M, M, M, M, 0, 654311423, 654311423));
                je8Var.setImage(2131231106);
                je8Var.setOnLongClickListener(new au(this, (byte) 8));
                je8Var.setContentDescription(on6.M0(2131754916, null));
                je8Var.setNextFocusForwardId(2131296594);
                je8Var.setAccessibilityTraversalBefore(2131296594);
            } else if (i2 == 10) {
                this.n = je8Var;
                je8Var.setBackground(f(je8Var));
                int M2 = cm.M(30.0f);
                je8Var.setForeground(j6c.g0(M2, M2, M2, M2, 0, 654311423, 654311423));
                je8Var.setContentDescription(on6.M0(2131754877, null));
                je8Var.setImage(2131231197);
                je8Var.setNextFocusForwardId(2131296595);
                je8Var.setAccessibilityTraversalBefore(2131296595);
            } else {
                je8Var.setBackground(f(je8Var));
                int M3 = cm.M(30.0f);
                je8Var.setForeground(j6c.g0(M3, M3, M3, M3, 0, 654311423, 654311423));
                je8Var.setContentDescription(i2 + "");
                je8Var.setNum(i2);
                if (i2 == 0) {
                    je8Var.setNextFocusForwardId(2131296604);
                    je8Var.setAccessibilityTraversalBefore(2131296604);
                } else if (i2 == 9) {
                    if (g()) {
                        je8Var.setNextFocusForwardId(2131296606);
                        je8Var.setAccessibilityTraversalBefore(2131296606);
                    } else {
                        je8Var.setNextFocusForwardId(2131296594);
                        je8Var.setAccessibilityTraversalBefore(2131296594);
                    }
                } else {
                    int i3 = iArr[i2 + 1];
                    je8Var.setNextFocusForwardId(i3);
                    je8Var.setAccessibilityTraversalBefore(i3);
                }
            }
            je8Var.setId(iArr[i2]);
            je8Var.setOnClickListener(new View.OnClickListener(this) {
                public final me8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    me8 me8Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b = r2;
                    me8 me8Var2 = this.b;
                    switch (b) {
                        case 0:
                            me8Var2.n(false);
                            return;
                        case 1:
                            me8Var2.b();
                            return;
                        default:
                            LinkedList linkedList4 = me8Var2.c0;
                            LinkedList linkedList5 = me8Var2.b0;
                            he8 he8Var2 = me8Var2.s;
                            if (me8Var2.j0 && !me8Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        he8Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        me8Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) he8Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) he8Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) he8Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            me8Var = me8Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                he8Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int i6 = 1;
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i7 = length;
                                            while (i7 < i5) {
                                                TextView textView22 = (TextView) arrayList2.get(i7);
                                                me8 me8Var3 = me8Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = he8Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, property5, fArr5));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i7);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr6 = new float[i32];
                                                    fArr6[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property4, fArr6));
                                                    float[] fArr7 = new float[i32];
                                                    fArr7[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property3, fArr7));
                                                    float[] fArr8 = new float[i32];
                                                    fArr8[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property2, fArr8));
                                                    float[] fArr9 = new float[i32];
                                                    fArr9[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property, fArr9));
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = he8Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                me8Var2 = me8Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            me8Var = me8Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), property5, he8Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), property5, he8Var2.c(i8)));
                                            }
                                            ah0 ah0Var = (ah0) he8Var2.f;
                                            if (ah0Var != null) {
                                                cm.r(ah0Var);
                                                he8Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) he8Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            he8Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) he8Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) he8Var2.e).addListener(new ge8(he8Var2, (byte) 1));
                                            ((AnimatorSet) he8Var2.e).start();
                                            ((me8) he8Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        me8Var = me8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                me8 me8Var4 = me8Var;
                                if (intValue != 11) {
                                    Drawable drawable = me8Var4.a;
                                    if (drawable instanceof rt7) {
                                        rt7 rt7Var = (rt7) drawable;
                                        rt7Var.A = null;
                                        rt7Var.A();
                                        float f = rt7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                rt7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            rt7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                me8Var4.a(rt7Var);
                                            } else {
                                                LinkedList linkedList6 = linkedList2;
                                                linkedList6.offer(new w37(me8Var4, z3, rt7Var, (byte) 7));
                                                LinkedList linkedList7 = linkedList;
                                                linkedList7.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (int i9 = z; i9 < linkedList6.size(); i9++) {
                                                    Runnable runnable = (Runnable) linkedList6.get(i9);
                                                    Boolean bool = (Boolean) linkedList7.get(i9);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) i9));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (int i10 = z; i10 < size; i10++) {
                                                    linkedList6.remove((Runnable) arrayList4.get(i10));
                                                }
                                                Collections.sort(arrayList5, new ku7((byte) 5));
                                                int size2 = arrayList5.size();
                                                for (int i11 = z; i11 < size2; i11++) {
                                                    linkedList7.remove(((Integer) arrayList5.get(i11)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) he8Var2.d).length() == 4) {
                                    me8Var4.n(z);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
            });
            this.f.add(je8Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), zdf.e(60, 60, 51));
        }
        c();
    }

    public final void a(rt7 rt7Var) {
        j7b j7bVar = this.a0;
        if (j7bVar != null && j7bVar.f) {
            j7bVar.d();
        }
        ns4 ns4Var = new ns4(0.0f);
        rt7Var.A = new td8(ns4Var, (byte) 1);
        rt7Var.A();
        j7b j7bVar2 = new j7b(ns4Var);
        j7bVar2.m = fr1.k(100.0f, 300.0f, 1.0f);
        this.a0 = j7bVar2;
        j7bVar2.a(new y31(this, rt7Var, (byte) 4));
        this.a0.b(new z20(rt7Var, (byte) 9));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        oe8 oe8Var;
        if (!this.T && (X = cm.X(getContext())) != null && this.n.getVisibility() == 0 && !a.x) {
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                ArrayList arrayList = launchActivity.D0;
                if (arrayList.isEmpty() && (oe8Var = launchActivity.C0) != null) {
                    if (this != oe8Var.b) {
                        return;
                    }
                } else if (y40.g(1, arrayList) != this) {
                    return;
                }
            }
            try {
                if (new al0(new zk0(getContext())).a(15) == 0 && j8f.d() && !j8f.a()) {
                    y2a y2aVar = new y2a(LaunchActivity.L1, ud.k(getContext()), new rq0(this, (byte) 1));
                    dl0 dl0Var = new dl0();
                    dl0Var.a = on6.M0(2131743372, null);
                    dl0Var.c = on6.M0(2131743314, null);
                    dl0Var.d = (byte) 15;
                    y2aVar.S(dl0Var.a(), null);
                    o(false);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void c() {
        int i;
        int i2;
        boolean g = g();
        if (g) {
            i = 0;
        } else {
            i = 8;
        }
        je8 je8Var = this.n;
        je8Var.setVisibility(i);
        if (hwa.q == 1) {
            this.I.setVisibility(je8Var.getVisibility());
        }
        if (hwa.q == 1) {
            i2 = 2131751075;
        } else if (g) {
            i2 = 2131751076;
        } else {
            i2 = 2131751077;
        }
        this.c.setText(on6.M0(i2, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > hwa.t) {
            long j = hwa.s - (elapsedRealtime - hwa.t);
            hwa.s = j;
            if (j < 0) {
                hwa.s = 0L;
            }
        }
        hwa.t = elapsedRealtime;
        hwa.x();
        long j2 = hwa.s;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        zi7 zi7Var = this.g0;
        TextView textView = this.y;
        if (i > 0) {
            int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
            if (max != this.h0) {
                textView.setText(on6.a0(null, null, 2131743557, on6.G(max, "Seconds", new Object[0])));
                this.h0 = max;
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                frameLayout.setVisibility(4);
                o(false);
                cm.w1(editTextBoldCursor);
            }
            cm.r(zi7Var);
            cm.g3(zi7Var, 100L);
            return;
        }
        cm.r(zi7Var);
        if (textView.getVisibility() == 0) {
            textView.setVisibility(4);
            frameLayout.setVisibility(0);
            o(true);
            if (hwa.q == 1) {
                cm.H3(editTextBoldCursor);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && hwa.w) {
                b();
            }
        } else if (i == v18.q0 && objArr[0] != this) {
            setVisibility(8);
            j();
        }
    }

    public final void e() {
        boolean z;
        float f;
        float f2;
        he8 he8Var = this.s;
        if (he8Var != null && ((StringBuilder) he8Var.d).length() <= 0) {
            z = false;
        } else {
            z = true;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            ViewPropertyAnimator animate = frameLayout.animate();
            float f3 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 0.8f;
            } else {
                f2 = 1.0f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (z) {
                f3 = 0.8f;
            }
            wz8.u(scaleX.scaleY(f3), i83.h, 320L);
        }
    }

    public final le8 f(je8 je8Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new ce8((byte) 0);
        if (Build.VERSION.SDK_INT < 29) {
            nn0Var.d(1308622847, 1308622847);
            nn0Var.c(452984831, 452984831);
            float O = cm.O(1.0f);
            float O2 = cm.O(0.6666667f);
            nn0Var.f = O;
            nn0Var.h = O2;
        }
        hn0 c = this.M.c(je8Var, nn0Var, true);
        c.s(cm.M(30.0f));
        return new le8(c);
    }

    public final boolean g() {
        if (cm.X(getContext()) != null && hwa.C) {
            try {
                Context context = a.b;
                if (vp4.b(context) && vp4.a(context) && j8f.d()) {
                    if (!j8f.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        k96 k96Var = this.i0;
        if (k96Var != null && k96Var.c()) {
            cm.w1(this.r);
            return false;
        }
        return true;
    }

    public final void k() {
        cm.r(this.g0);
    }

    public final void l() {
        if (!this.T) {
            d();
            if (this.y.getVisibility() != 0) {
                if (hwa.q == 1) {
                    EditTextBoldCursor editTextBoldCursor = this.r;
                    if (editTextBoldCursor != null) {
                        editTextBoldCursor.requestFocus();
                        cm.H3(editTextBoldCursor);
                    }
                    cm.g3(new zd8(this, (byte) 0), 200L);
                }
                b();
            }
        }
    }

    public final void m(boolean z, int i, int i2, xb6 xb6Var) {
        View currentFocus;
        boolean z2;
        sf0 sf0Var;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = cm.X(getContext());
        int i5 = hwa.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            cm.w1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = j6c.p0() instanceof rt7;
        gfa gfaVar = this.w;
        if (z3) {
            z2 = !j6c.I.o();
            this.a = j6c.p0();
            gfaVar.setBackgroundColor(-1090519040);
        } else {
            if (j6c.V && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(j6c.H0()) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(j6c.H0())) {
                e6c e6cVar = j6c.I.m0;
                if (e6cVar != null && (i3 = e6cVar.d) != 0 && (i4 = e6cVar.e) != 0) {
                    sf0Var = new sf0(sf0.c(e6cVar.h), new int[]{i3, i4});
                } else {
                    sf0Var = null;
                }
                this.a = sf0Var;
                if (sf0Var == null) {
                    this.a = j6c.p0();
                }
                if (this.a instanceof sf0) {
                    gfaVar.setBackgroundColor(570425344);
                } else {
                    gfaVar.setBackgroundColor(-1090519040);
                }
            } else {
                if (!"d".equals(j6c.H0())) {
                    String H0 = j6c.H0();
                    if (!j6c.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(H0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(H0)) {
                        Drawable p0 = j6c.p0();
                        this.a = p0;
                        if (p0 instanceof sf0) {
                            gfaVar.setBackgroundColor(570425344);
                        } else if (p0 != null) {
                            gfaVar.setBackgroundColor(-1090519040);
                        } else {
                            gfaVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                gfaVar.setBackgroundColor(-11436898);
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof rt7) {
            rt7 rt7Var = (rt7) drawable;
            int[] iArr = rt7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = j6c.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new rt7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (rt7Var.t != null && rt7Var.s < 0) {
                gfaVar.setBackgroundColor(2130706432);
            } else {
                gfaVar.setBackgroundColor(570425344);
            }
            ((rt7) this.a).t(gfaVar);
        }
        this.x.setText(on6.M0(2131754217, null));
        int i7 = hwa.q;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        b6 b6Var = this.e;
        he8 he8Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            he8Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(129);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            he8Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        he8Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new fe8(this, i, i2, xb6Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            ei9 ei9Var = this.Q;
            ei9Var.setScaleX(1.0f);
            ei9Var.setScaleY(1.0f);
            ei9Var.i();
            ei9Var.getAnimatedDrawable().J(38, false, false);
            if (xb6Var != null) {
                xb6Var.run();
            }
        }
        setOnTouchListener(new a72((byte) 11));
    }

    public final void n(boolean z) {
        String str;
        if (!this.T && getVisibility() == 0) {
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (!z) {
                if (hwa.s <= 0) {
                    int i = hwa.q;
                    he8 he8Var = this.s;
                    if (i == 0) {
                        str = ((StringBuilder) he8Var.d).toString();
                    } else if (i != 1) {
                        str = "";
                    } else {
                        str = editTextBoldCursor.getText().toString();
                    }
                    int length = str.length();
                    FrameLayout frameLayout = this.b;
                    uy0 uy0Var = uy0.NOTIFICATION_ERROR;
                    if (length == 0) {
                        uy0Var.a();
                        int i2 = -this.f0;
                        this.f0 = i2;
                        cm.D3(i2, frameLayout, null);
                        return;
                    } else if (!hwa.g(str)) {
                        hwa.r();
                        if (hwa.s > 0) {
                            d();
                        }
                        editTextBoldCursor.setText("");
                        he8Var.b(true);
                        uy0Var.a();
                        int i3 = -this.f0;
                        this.f0 = i3;
                        cm.D3(i3, frameLayout, null);
                        Drawable drawable = this.a;
                        if (drawable instanceof rt7) {
                            rt7 rt7Var = (rt7) drawable;
                            LinkedList linkedList = this.b0;
                            linkedList.clear();
                            LinkedList linkedList2 = this.c0;
                            linkedList2.clear();
                            j7b j7bVar = this.a0;
                            if (j7bVar != null && j7bVar.f) {
                                linkedList.offer(new pt7(rt7Var, (byte) 2));
                                linkedList2.offer(Boolean.FALSE);
                                return;
                            }
                            rt7Var.p(true);
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            }
            this.T = true;
            k();
            hwa.u = 0;
            editTextBoldCursor.clearFocus();
            cm.w1(editTextBoldCursor);
            if (j8f.d() && j8f.a()) {
                try {
                    j8f.c().deleteEntry("tmessages_passcode");
                } catch (KeyStoreException e) {
                    pj4.g(e, true);
                }
                j8f.c = null;
                j8f.b(false);
            }
            hwa.w = false;
            hwa.x();
            v18.e().k(v18.p0, new Object[0]);
            setOnTouchListener(null);
            ke8 ke8Var = this.S;
            if (ke8Var != null) {
                ke8Var.b(this);
            }
            AnimatorSet animatorSet = this.U;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.U = null;
            }
            AnimatorSet animatorSet2 = this.V;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
                this.V = null;
            }
            ei9 ei9Var = this.Q;
            ei9Var.getAnimatedDrawable().L(71);
            ei9Var.getAnimatedDrawable().J(37, false, false);
            ei9Var.d();
            cm.f3(new zd8(this, (byte) 1));
        }
    }

    public final void o(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j0 = z;
        float alpha = this.e.getAlpha();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
        this.k0 = ofFloat;
        ofFloat.addUpdateListener(new ae8(this, (byte) 1));
        this.k0.addListener(new ro4((byte) 18, this, z));
        this.k0.setInterpolator(i83.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.S1);
        v18.e().b(this, v18.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new k96((View) getParent(), false, new hi7(this, (byte) 9));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.T = true;
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W.cancel();
            this.W = null;
        }
        v18.e().n(this, v18.S1);
        v18.e().n(this, v18.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        View rootView = getRootView();
        int height = (rootView.getHeight() - cm.m) - cm.r1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (hwa.q == 1 && (cm.R1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            if (frameLayout.getTag() != null) {
                i5 = ((Integer) frameLayout.getTag()).intValue();
            } else {
                i5 = 0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((i5 + layoutParams.height) - (this.K / 2)) - cm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean R1 = cm.R1();
        ei9 ei9Var = this.Q;
        if (!R1 && getContext().getResources().getConfiguration().orientation == 2) {
            int M = iArr[1] - cm.M(100.0f);
            this.P = M;
            ei9Var.setTranslationY(M);
            return;
        }
        int M2 = iArr[1] - cm.M(100.0f);
        this.P = M2;
        ei9Var.setTranslationY(M2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i);
        int i8 = cm.q.y;
        int M = cm.M(28.0f);
        int M2 = cm.M(16.0f);
        int M3 = cm.M(60.0f);
        if (!cm.R1() && getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        View view = this.J;
        if (view != null) {
            if (hwa.q == 1) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            view.setVisibility(i7);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        ei9 ei9Var = this.Q;
        if (z) {
            if (hwa.q == 0) {
                f3 = 29.0f;
                f4 = size / 2.0f;
            } else {
                f3 = 29.0f;
                f4 = size;
            }
            ei9Var.setTranslationX((f4 / 2.0f) - cm.M(f3));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (hwa.q == 0) {
                i5 = size / 2;
            } else {
                i5 = size;
            }
            layoutParams.width = i5;
            layoutParams.height = cm.M(180.0f);
            int E = wz8.E(140.0f, i8, 2);
            if (hwa.q == 0) {
                i6 = cm.M(40.0f);
            } else {
                i6 = 0;
            }
            layoutParams.topMargin = E + i6;
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i8;
            int i9 = size / 2;
            layoutParams2.leftMargin = i9;
            layoutParams2.topMargin = cm.m;
            layoutParams2.width = i9;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + cm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            ei9Var.setTranslationX((size / 2.0f) - cm.M(29.0f));
            int i10 = cm.m;
            if (cm.R1()) {
                if (size > cm.M(498.0f)) {
                    i3 = wz8.E(498.0f, size, 2);
                    size = cm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i8 > cm.M(528.0f)) {
                    i10 = wz8.E(528.0f, i8, 2);
                    i8 = cm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            int i11 = i8 / 3;
            if (hwa.q == 0) {
                i4 = cm.M(40.0f);
            } else {
                i4 = 0;
            }
            layoutParams4.height = i11 + i4;
            layoutParams4.width = size;
            layoutParams4.topMargin = i10;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i10));
            frameLayout2.setLayoutParams(layoutParams4);
            int i12 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + cm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (cm.R1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i13 = i8 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (cm.R1()) {
                layoutParams6.topMargin = (i8 - i13) / 2;
            } else {
                layoutParams6.topMargin = i12;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        if (z) {
            f2 = 52.0f;
        } else {
            f2 = f;
        }
        int M4 = cm.M(f2);
        for (int i14 = 0; i14 < 12; i14++) {
            int i15 = 10;
            if (i14 != 0) {
                if (i14 == 10) {
                    i15 = 11;
                } else if (i14 == 11) {
                    i15 = 9;
                } else {
                    i15 = i14 - 1;
                }
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i14);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((M3 + M2) * (i15 / 3)) + M4;
            layoutParams7.leftMargin = (M3 + M) * (i15 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(ke8 ke8Var) {
        this.S = ke8Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
