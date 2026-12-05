package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.SpannedString;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.GroupCreateCheckBox;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.RadioButton;
public final class lwb {
    public final View a;
    public final Paint[] b;
    public final Drawable[] c;
    public final Class[] d;
    public final int e;
    public final String f;
    public kwb g;
    public int h;
    public final boolean[] i;
    public final int j;
    public final String[] k;
    public final HashMap l;
    public final HashMap m;
    public hvb n;

    public lwb(View view, int i, Class[] clsArr, String[] strArr, Drawable[] drawableArr, kwb kwbVar, int i2) {
        this.i = new boolean[1];
        this.e = i2;
        this.b = null;
        this.c = drawableArr;
        this.a = view;
        this.j = i;
        this.d = clsArr;
        this.k = strArr;
        this.g = kwbVar;
        this.l = new HashMap();
        this.m = new HashMap();
        if (view instanceof pw3) {
            this.a = ((pw3) view).getEditText();
        }
    }

    public static boolean b(int i, View view) {
        if (i >= 0 && view != null) {
            Object tag = view.getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(Object obj, View view, int i) {
        TextView nextTextView;
        TextView nextTextView2;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        boolean z = obj instanceof View;
        if (z) {
            ((View) obj).invalidate();
        }
        String str = this.f;
        if (str != null && (obj instanceof x89)) {
            ((x89) obj).h(i, str);
        }
        int i2 = this.j;
        if ((131072 & i2) != 0 && z) {
            obj = ((View) obj).getBackground();
        }
        Drawable drawable4 = null;
        if ((i2 & 1) != 0 && (obj instanceof View)) {
            View view2 = (View) obj;
            Drawable background = view2.getBackground();
            if (background instanceof v77) {
                v77 v77Var = (v77) background;
                v77Var.a.setColor(i);
                v77Var.b = null;
                return;
            }
            view2.setBackgroundColor(i);
        } else if (obj instanceof bw3) {
            if ((8388608 & i2) != 0) {
                bw3 bw3Var = (bw3) obj;
                bw3Var.setHintColor(i);
                bw3Var.setHintTextColor(i);
            } else if ((i2 & 16777216) != 0) {
                ((bw3) obj).setCursorColor(i);
            } else {
                ((bw3) obj).setTextColor(i);
            }
        } else if (obj instanceof gta) {
            if ((i2 & 2) != 0) {
                ((gta) obj).setLinkTextColor(i);
            } else {
                ((gta) obj).setTextColor(i);
            }
        } else {
            boolean z2 = false;
            if (obj instanceof TextView) {
                TextView textView = (TextView) obj;
                if ((i2 & 8) != 0) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    if (compoundDrawables != null) {
                        for (Drawable drawable5 : compoundDrawables) {
                            if (drawable5 != null) {
                                drawable5.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            }
                        }
                    }
                } else if ((i2 & 2) != 0) {
                    textView.getPaint().linkColor = i;
                    textView.invalidate();
                } else if ((i2 & 33554432) != 0) {
                    CharSequence text = textView.getText();
                    if (text instanceof SpannedString) {
                        SpannedString spannedString = (SpannedString) text;
                        ofc[] ofcVarArr = (ofc[]) spannedString.getSpans(0, spannedString.length(), ofc.class);
                        if (ofcVarArr != null && ofcVarArr.length > 0) {
                            for (ofc ofcVar : ofcVarArr) {
                                ofcVar.b = i;
                            }
                        }
                    }
                } else {
                    textView.setTextColor(i);
                }
            } else if (obj instanceof ImageView) {
                ImageView imageView = (ImageView) obj;
                Drawable drawable6 = imageView.getDrawable();
                if (drawable6 instanceof qo2) {
                    if ((i2 & 32) != 0) {
                        drawable3 = ((qo2) drawable6).a;
                    } else {
                        drawable3 = ((qo2) drawable6).b;
                    }
                    if (drawable3 != null) {
                        drawable3.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        return;
                    }
                    return;
                }
                imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
            } else if (obj instanceof bf0) {
                bf0 bf0Var = (bf0) obj;
                if (bf0Var.getImageReceiver() != null) {
                    drawable4 = bf0Var.getImageReceiver().n0;
                }
                if (drawable4 instanceof qo2) {
                    if ((i2 & 32) != 0) {
                        drawable2 = ((qo2) drawable4).a;
                    } else {
                        drawable2 = ((qo2) drawable4).b;
                    }
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                } else if (drawable4 != null) {
                    drawable4.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                }
            } else if (obj instanceof Drawable) {
                if (obj instanceof z66) {
                    if ((i2 & 32) != 0) {
                        z66.k.setColor(i);
                    } else {
                        ((z66) obj).h.setColor(i);
                    }
                } else if (obj instanceof qo2) {
                    if ((i2 & 32) != 0) {
                        drawable = ((qo2) obj).a;
                    } else {
                        drawable = ((qo2) obj).b;
                    }
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                } else if (!(obj instanceof StateListDrawable) && !(obj instanceof RippleDrawable)) {
                    if (obj instanceof GradientDrawable) {
                        ((GradientDrawable) obj).setColor(i);
                    } else {
                        ((Drawable) obj).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                } else {
                    Drawable drawable7 = (Drawable) obj;
                    if ((i2 & 65536) != 0) {
                        z2 = true;
                    }
                    lvb.F1(drawable7, i, z2);
                }
            } else if (obj instanceof CheckBox) {
                if ((i2 & 8192) != 0) {
                    ((CheckBox) obj).setBackgroundColor(i);
                } else if ((i2 & 16384) != 0) {
                    ((CheckBox) obj).setCheckColor(i);
                }
            } else if (!(obj instanceof GroupCreateCheckBox)) {
                if (obj instanceof RadioButton) {
                    if ((i2 & 8192) != 0) {
                        RadioButton radioButton = (RadioButton) obj;
                        radioButton.setBackgroundColor(i);
                        radioButton.invalidate();
                    } else if ((i2 & 16384) != 0) {
                        RadioButton radioButton2 = (RadioButton) obj;
                        radioButton2.setCheckedColor(i);
                        radioButton2.invalidate();
                    }
                } else if (obj instanceof TextPaint) {
                    if ((i2 & 2) != 0) {
                        ((TextPaint) obj).linkColor = i;
                    } else {
                        ((TextPaint) obj).setColor(i);
                    }
                } else if (obj instanceof w86) {
                    if ((i2 & 2048) != 0) {
                        ((w86) obj).setProgressColor(i);
                    } else {
                        ((w86) obj).setBackColor(i);
                    }
                } else if (obj instanceof RadialProgressView) {
                    ((RadialProgressView) obj).setProgressColor(i);
                } else if (obj instanceof Paint) {
                    ((Paint) obj).setColor(i);
                    view.invalidate();
                } else if (obj instanceof n5a) {
                    if ((i2 & 2048) != 0) {
                        ((n5a) obj).setOuterColor(i);
                    } else {
                        ((n5a) obj).setInnerColor(i);
                    }
                } else if (obj instanceof a30) {
                    if ((33554432 & i2) != 0) {
                        for (int i3 = 0; i3 < 2; i3++) {
                            a30 a30Var = (a30) obj;
                            if (i3 == 0) {
                                nextTextView2 = a30Var.getTextView();
                            } else {
                                nextTextView2 = a30Var.getNextTextView();
                            }
                            if (nextTextView2 != null) {
                                CharSequence text2 = nextTextView2.getText();
                                if (text2 instanceof SpannedString) {
                                    SpannedString spannedString2 = (SpannedString) text2;
                                    ofc[] ofcVarArr2 = (ofc[]) spannedString2.getSpans(0, spannedString2.length(), ofc.class);
                                    if (ofcVarArr2 != null && ofcVarArr2.length > 0) {
                                        for (ofc ofcVar2 : ofcVarArr2) {
                                            ofcVar2.b = i;
                                        }
                                    }
                                }
                            }
                        }
                    } else if ((i2 & 4) != 0) {
                        if ((i2 & 262144) == 0 || b(this.e, (View) obj)) {
                            for (int i4 = 0; i4 < 2; i4++) {
                                a30 a30Var2 = (a30) obj;
                                if (i4 == 0) {
                                    nextTextView = a30Var2.getTextView();
                                } else {
                                    nextTextView = a30Var2.getNextTextView();
                                }
                                if (nextTextView != null) {
                                    nextTextView.setTextColor(i);
                                    CharSequence text3 = nextTextView.getText();
                                    if (text3 instanceof SpannedString) {
                                        SpannedString spannedString3 = (SpannedString) text3;
                                        ofc[] ofcVarArr3 = (ofc[]) spannedString3.getSpans(0, spannedString3.length(), ofc.class);
                                        if (ofcVarArr3 != null && ofcVarArr3.length > 0) {
                                            for (ofc ofcVar3 : ofcVarArr3) {
                                                ofcVar3.b = i;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                ((GroupCreateCheckBox) obj).updateColors();
                throw null;
            }
        }
    }

    public final int c() {
        Integer num;
        hvb hvbVar = this.n;
        int i = this.e;
        if (hvbVar != null) {
            num = Integer.valueOf(hvbVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return lvb.w0(null, i, false);
    }

    public final void d(int i, View view) {
        Class[] clsArr;
        TextView nextTextView;
        boolean z;
        boolean z2;
        String str;
        Field field;
        Object obj;
        if (view != null && (clsArr = this.d) != null) {
            for (int i2 = 0; i2 < clsArr.length; i2++) {
                Class cls = clsArr[i2];
                if (cls != null && cls.isInstance(view)) {
                    view.invalidate();
                    int i3 = this.j;
                    int i4 = 262144 & i3;
                    String[] strArr = this.k;
                    int i5 = this.e;
                    if (i4 != 0 && !b(i5, view)) {
                        z = false;
                    } else {
                        view.invalidate();
                        if (strArr == null && (i3 & 32) != 0) {
                            Drawable background = view.getBackground();
                            if (background != null) {
                                if ((i3 & 16) != 0) {
                                    if (background instanceof qo2) {
                                        Drawable drawable = ((qo2) background).a;
                                        if (drawable instanceof ColorDrawable) {
                                            ((ColorDrawable) drawable).setColor(i);
                                        }
                                    }
                                } else {
                                    if (background instanceof qo2) {
                                        background = ((qo2) background).b;
                                    } else if ((background instanceof StateListDrawable) || (background instanceof RippleDrawable)) {
                                        if ((i3 & 65536) != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        lvb.F1(background, i, z2);
                                    }
                                    if (background != null) {
                                        background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                                    }
                                }
                            }
                        } else if ((i3 & 16) != 0) {
                            view.setBackgroundColor(i);
                        } else if ((i3 & 4) != 0) {
                            if (view instanceof TextView) {
                                ((TextView) view).setTextColor(i);
                            } else if (view instanceof a30) {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    a30 a30Var = (a30) view;
                                    if (i6 == 0) {
                                        nextTextView = a30Var.getTextView();
                                    } else {
                                        nextTextView = a30Var.getNextTextView();
                                    }
                                    if (nextTextView != null) {
                                        nextTextView.setTextColor(i);
                                    }
                                }
                            }
                        } else if ((536870912 & i3) == 0) {
                            if ((i3 & 4096) != 0) {
                                view.setBackgroundDrawable(lvb.L0(false));
                            } else if ((i3 & 268435456) != 0) {
                                view.setBackgroundDrawable(lvb.L0(true));
                            }
                        }
                        z = true;
                    }
                    if (strArr != null) {
                        if (i2 < strArr.length && (str = strArr[i2]) != null) {
                            String str2 = cls + "_" + str;
                            HashMap hashMap = this.m;
                            if (hashMap == null || !hashMap.containsKey(str2)) {
                                HashMap hashMap2 = this.l;
                                if (hashMap2 != null) {
                                    try {
                                        field = (Field) hashMap2.get(str2);
                                    } catch (Throwable th) {
                                        ef4.g(th, true);
                                        if (hashMap != null) {
                                            hashMap.put(str2, Boolean.TRUE);
                                        }
                                    }
                                } else {
                                    field = null;
                                }
                                if (field == null && (field = cls.getDeclaredField(str)) != null) {
                                    field.setAccessible(true);
                                    if (hashMap2 != null) {
                                        hashMap2.put(str2, field);
                                    }
                                }
                                if (field != null && (obj = field.get(view)) != null && (z || !(obj instanceof View) || b(i5, (View) obj))) {
                                    if (obj instanceof Integer) {
                                        field.set(view, Integer.valueOf(i));
                                    } else {
                                        a(obj, view, i);
                                    }
                                }
                            }
                        }
                    } else if (view instanceof ch5) {
                        ((ch5) view).updateColors();
                    }
                }
            }
        }
    }

    public final void e(int i, boolean z, boolean z2) {
        Drawable[] compoundDrawables;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2 = this.e;
        if (z2) {
            lvb.y1(i2, i, z);
        }
        Paint[] paintArr = this.b;
        int i3 = this.j;
        if (paintArr != null) {
            for (int i4 = 0; i4 < paintArr.length; i4++) {
                if ((i3 & 2) != 0) {
                    Paint paint = paintArr[i4];
                    if (paint instanceof TextPaint) {
                        ((TextPaint) paint).linkColor = i;
                    }
                }
                paintArr[i4].setColor(i);
            }
        }
        Drawable[] drawableArr = this.c;
        if (drawableArr != null) {
            for (Drawable drawable : drawableArr) {
                if (drawable != null) {
                    if (drawable instanceof ee0) {
                        ((ee0) drawable).a(i);
                    } else if (drawable instanceof p0a) {
                        ((p0a) drawable).b(i);
                    } else if (drawable instanceof u89) {
                        String str = this.f;
                        if (str != null) {
                            ((u89) drawable).M(i, str);
                        }
                    } else if (drawable instanceof qo2) {
                        if ((i3 & 32) != 0) {
                            ((qo2) drawable).a.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        } else {
                            ((qo2) drawable).b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    } else if (drawable instanceof pc0) {
                        ((pc0) drawable).g(i);
                    } else if (drawable instanceof AnimatedArrowDrawable) {
                        AnimatedArrowDrawable animatedArrowDrawable = (AnimatedArrowDrawable) drawable;
                        animatedArrowDrawable.a.setColor(i);
                        animatedArrowDrawable.invalidateSelf();
                    } else {
                        drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
            }
        }
        Class[] clsArr = this.d;
        View view = this.a;
        if (view != null && clsArr == null && this.k == null && ((i3 & 262144) == 0 || b(i2, view))) {
            if ((i3 & 1) != 0) {
                Drawable background = view.getBackground();
                if (background instanceof v77) {
                    v77 v77Var = (v77) background;
                    v77Var.a.setColor(i);
                    v77Var.b = null;
                } else {
                    view.setBackgroundColor(i);
                }
            }
            if ((i3 & 32) != 0) {
                if ((i3 & 2048) != 0) {
                    if (view instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) view).setErrorLineColor(i);
                    }
                } else {
                    Drawable background2 = view.getBackground();
                    if (background2 instanceof qo2) {
                        if ((i3 & 65536) != 0) {
                            background2 = ((qo2) background2).a;
                        } else {
                            background2 = ((qo2) background2).b;
                        }
                    }
                    if (background2 != null) {
                        if (!(background2 instanceof StateListDrawable) && !(background2 instanceof RippleDrawable)) {
                            if (background2 instanceof ShapeDrawable) {
                                ((ShapeDrawable) background2).getPaint().setColor(i);
                            } else {
                                background2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            }
                        } else {
                            if ((i3 & 65536) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            lvb.F1(background2, i, z5);
                        }
                    }
                }
            }
        }
        if (view instanceof a) {
            if ((i3 & 64) != 0) {
                ((a) view).L(i, false);
            }
            if ((i3 & 128) != 0) {
                ((a) view).setTitleColor(i);
            }
            if ((i3 & 256) != 0) {
                ((a) view).K(i, false);
            }
            if ((i3 & 1024) != 0) {
                ((a) view).setSubtitleColor(i);
            }
            if ((2097152 & i3) != 0) {
                ((a) view).setActionModeTopColor(i);
            }
            if ((67108864 & i3) != 0) {
                ((a) view).P(i, true);
            }
            if ((134217728 & i3) != 0) {
                ((a) view).P(i, false);
            }
            if ((1073741824 & i3) != 0) {
                a aVar = (a) view;
                if ((i3 & 8) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                aVar.N(i, z4, false);
            }
            if ((Integer.MIN_VALUE & i3) != 0) {
                ((a) view).M(i, false);
            }
        }
        if (view instanceof f54) {
            if ((i3 & 4) != 0) {
                ((f54) view).setTextColor(i);
            } else if ((i3 & 2048) != 0) {
                ((f54) view).setProgressBarColor(i);
            }
        }
        if (view instanceof RadialProgressView) {
            ((RadialProgressView) view).setProgressColor(i);
        } else if (view instanceof w86) {
            if ((i3 & 2048) != 0) {
                ((w86) view).setProgressColor(i);
            } else {
                ((w86) view).setBackColor(i);
            }
        } else if (view instanceof ty2) {
            ((ty2) view).updateColors();
        } else if ((view instanceof n5a) && (i3 & 2048) != 0) {
            ((n5a) view).setOuterColor(i);
        }
        if ((i3 & 4) != 0 && ((i3 & 262144) == 0 || b(i2, view))) {
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i);
            } else if (view instanceof NumberTextView) {
                ((NumberTextView) view).setTextColor(i);
            } else if (view instanceof gta) {
                ((gta) view).setTextColor(i);
            } else if (view instanceof v92) {
                ((v92) view).setTextColor(i);
            }
        }
        if ((16777216 & i3) != 0 && (view instanceof EditTextBoldCursor)) {
            ((EditTextBoldCursor) view).setCursorColor(i);
        }
        if ((8388608 & i3) != 0) {
            if (view instanceof EditTextBoldCursor) {
                if ((i3 & 2048) != 0) {
                    ((EditTextBoldCursor) view).setHeaderHintColor(i);
                } else {
                    ((EditTextBoldCursor) view).setHintColor(i);
                }
            } else if (view instanceof EditText) {
                ((EditText) view).setHintTextColor(i);
            }
        }
        if ((i3 & 8) != 0 && ((262144 & i3) == 0 || b(i2, view))) {
            if (view instanceof ImageView) {
                if ((131072 & i3) != 0) {
                    Drawable drawable2 = ((ImageView) view).getDrawable();
                    if ((drawable2 instanceof StateListDrawable) || (drawable2 instanceof RippleDrawable)) {
                        if ((65536 & i3) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lvb.F1(drawable2, i, z3);
                    }
                } else {
                    ((ImageView) view).setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                }
            } else if (!(view instanceof bf0)) {
                if (view instanceof gta) {
                    ((gta) view).setSideDrawablesColor(i);
                } else if ((view instanceof TextView) && (compoundDrawables = ((TextView) view).getCompoundDrawables()) != null) {
                    for (Drawable drawable3 : compoundDrawables) {
                        if (drawable3 != null) {
                            drawable3.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                        }
                    }
                }
            }
        }
        if ((view instanceof ScrollView) && (i3 & 32768) != 0) {
            pl.w3((ScrollView) view, i);
        }
        if ((view instanceof vpc) && (i3 & 32768) != 0) {
            pl.y3((vpc) view, i);
        }
        boolean z6 = view instanceof td9;
        if (z6) {
            td9 td9Var = (td9) view;
            if ((i3 & 4096) != 0) {
                td9Var.setListSelectorColor(Integer.valueOf(i));
            }
            if ((33554432 & i3) != 0) {
                td9Var.D1();
            }
            if ((i3 & 32768) != 0) {
                td9Var.setGlowColor(i);
            }
        } else if (view != null && (clsArr == null || clsArr.length == 0)) {
            if ((i3 & 4096) != 0) {
                view.setBackgroundDrawable(lvb.L0(false));
            } else if ((i3 & 268435456) != 0) {
                view.setBackgroundDrawable(lvb.L0(true));
            }
        }
        if (clsArr != null) {
            if (z6) {
                td9 td9Var2 = (td9) view;
                td9Var2.getRecycledViewPool().a();
                int hiddenChildCount = td9Var2.getHiddenChildCount();
                for (int i5 = 0; i5 < hiddenChildCount; i5++) {
                    d(i, td9Var2.X(i5));
                }
                int cachedChildCount = td9Var2.getCachedChildCount();
                for (int i6 = 0; i6 < cachedChildCount; i6++) {
                    d(i, td9Var2.Q(i6));
                }
                int attachedScrapChildCount = td9Var2.getAttachedScrapChildCount();
                for (int i7 = 0; i7 < attachedScrapChildCount; i7++) {
                    d(i, td9Var2.P(i7));
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    d(i, viewGroup.getChildAt(i8));
                }
            }
            d(i, view);
        }
        kwb kwbVar = this.g;
        if (kwbVar != null) {
            kwbVar.b();
        }
        if (view != null) {
            view.invalidate();
        }
    }

    public lwb(View view, int i, Class[] clsArr, Paint paint, Drawable[] drawableArr, kwb kwbVar, int i2) {
        this.i = new boolean[1];
        this.e = i2;
        if (paint != null) {
            this.b = new Paint[]{paint};
        }
        this.c = drawableArr;
        this.a = view;
        this.j = i;
        this.d = clsArr;
        this.g = kwbVar;
        if (view instanceof pw3) {
            this.a = ((pw3) view).getEditText();
        }
    }

    public lwb(x89 x89Var, u89[] u89VarArr, String str, int i) {
        this.i = new boolean[1];
        this.e = i;
        this.f = str;
        this.c = u89VarArr;
        this.a = x89Var;
        this.j = 0;
        this.d = null;
    }

    public lwb(int i, View view) {
        this.i = new boolean[1];
        this.e = i;
        this.b = null;
        this.c = null;
        this.a = view;
        this.j = 262148;
        this.d = null;
        this.g = null;
        if (view instanceof pw3) {
            this.a = ((pw3) view).getEditText();
        }
    }
}
