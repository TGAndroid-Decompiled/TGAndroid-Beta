package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class fw extends FrameLayout implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public final dw d;
    public final ew e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public fw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.s = new Paint();
        this.a = bu5Var;
        this.b = dyVar;
        dw dwVar = new dw(this, activity, bu5Var);
        this.d = dwVar;
        dwVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        addView(dwVar, zdf.c(-2.0f, -1));
        ew ewVar = new ew(this, activity, bu5Var, dyVar);
        this.e = ewVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = cm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = cm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        v18.i(ewVar);
        dwVar.addView(ewVar, layoutParams);
        dwVar.setOnScrollChangeListener(new cw(bu5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = rx6.e(i, spannableString);
            if (e != 1) {
                if (e != 2) {
                    if (e == 3 && indexOf > i) {
                        spannableString.setSpan(new tn2(6), i, indexOf, 33);
                    }
                } else {
                    spannableString.setSpan(new tn2(20), i, i + 1, 33);
                }
            } else {
                spannableString.setSpan(new tn2(19), i, i + 1, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        char c;
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = rx6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = rx6.e(i, spannableString);
                for (int i3 = i; i3 < i2; i3++) {
                    if (e != 3 && i3 != i) {
                        c = spannableString.charAt(i3);
                    } else {
                        c = ' ';
                    }
                    cArr[i3] = c;
                }
                if (i2 < spannableString.length()) {
                    cArr[i2] = '\n';
                }
                i = i2 + 1;
            }
        }
        String str2 = new String(cArr);
        fi2 fi2Var = new fi2(this, spannableString, (byte) 28);
        p29 p29Var = ao2.a;
        if (str2.length() == spannableString.length()) {
            String b = p29.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                ao2.a.d(str2, b, new oa2(spannableString, fi2Var, (byte) 7));
            }
        }
        return spannableString;
    }

    public final void b(SpannableString spannableString) {
        setDiffMarkerSpans(spannableString);
        if (this.h == spannableString) {
            this.e.requestLayout();
            invalidate();
        }
    }

    @Override
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        int M = cm.M(16.0f);
        return wz8.h(this.a, 18.0f, this.c.m() + M);
    }

    @Override
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = cm.M(16.0f);
        return wz8.D(this.a, 18.0f, this.c.n() + M);
    }

    @Override
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = cm.M(16.0f);
        return wz8.D(this.a, 18.0f, this.c.o() + M);
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        StaticLayout staticLayout;
        int i;
        TL_iv.pageBlockPreformatted pageblockpreformatted = this.f;
        if (pageblockpreformatted != null) {
            int i2 = 0;
            if (pageblockpreformatted.diff) {
                ax axVar = this.c;
                if (axVar != null && (staticLayout = axVar.d) != null) {
                    CharSequence text = staticLayout.getText();
                    int top = this.e.getTop() + this.d.getTop();
                    int lineCount = staticLayout.getLineCount();
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        int e = rx6.e(staticLayout.getLineStart(i3), text);
                        Paint paint = this.s;
                        if (e == 1) {
                            paint.setColor(640993113);
                        } else if (e == 2) {
                            paint.setColor(654261040);
                        }
                        float lineTop = staticLayout.getLineTop(i3) + top;
                        float measuredWidth = getMeasuredWidth();
                        int lineBottom = staticLayout.getLineBottom(i3) + top;
                        if (i3 == lineCount - 1) {
                            i = this.r;
                        } else {
                            i = 0;
                        }
                        canvas.drawRect(0.0f, lineTop, measuredWidth, lineBottom + i, paint);
                    }
                    return;
                }
                return;
            }
            if (pageblockpreformatted.continuesPrev) {
                M = 0.0f;
            } else {
                M = cm.M(8.0f);
            }
            float f = M;
            float measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!this.f.continuesNext) {
                i2 = cm.M(8.0f);
            }
            canvas.drawRect(0.0f, f, measuredWidth2, measuredHeight - i2, o.u1);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, axVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        dw dwVar = this.d;
        dwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, dwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        int i;
        int M;
        int M2;
        int M3;
        dy dyVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i2 = 0;
        if (pageblockpreformatted.diff && (dyVar = this.b) != null) {
            i = dyVar.L;
        } else {
            i = 0;
        }
        dw dwVar = this.d;
        dwVar.setScrollX(i);
        this.n = false;
        dwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        if (pageblockpreformatted.continuesPrev) {
            M = 0;
        } else {
            M = cm.M(8.0f);
        }
        if (pageblockpreformatted.continuesNext) {
            M2 = 0;
        } else {
            M2 = cm.M(8.0f);
        }
        dwVar.setPadding(0, M, 0, M2);
        ew ewVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        if (pageblockpreformatted.continuesPrev) {
            M3 = 0;
        } else {
            M3 = cm.M(12.0f);
        }
        marginLayoutParams.topMargin = M3;
        if (!pageblockpreformatted.continuesNext) {
            i2 = cm.M(12.0f);
        }
        marginLayoutParams.bottomMargin = i2;
        ewVar.requestLayout();
    }
}
