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
import org.telegram.ui.l;
public final class nw extends FrameLayout implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public final mw d;
    public final bd e;
    public llc f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public nw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.s = new Paint();
        this.a = gm5Var;
        this.b = iyVar;
        mw mwVar = new mw(this, activity, gm5Var, (byte) 0);
        this.d = mwVar;
        mwVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        addView(mwVar, g2i.c(-2.0f, -1));
        bd bdVar = new bd(this, activity, gm5Var, iyVar);
        this.e = bdVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = pm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = pm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        ws7.i(bdVar);
        mwVar.addView(bdVar, layoutParams);
        mwVar.setOnScrollChangeListener(new lw(gm5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = ip6.e(i, spannableString);
            if (e != 1) {
                if (e != 2) {
                    if (e == 3 && indexOf > i) {
                        spannableString.setSpan(new mk2(6), i, indexOf, 33);
                    }
                } else {
                    spannableString.setSpan(new mk2(20), i, i + 1, 33);
                }
            } else {
                spannableString.setSpan(new mk2(19), i, i + 1, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        char c;
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = ip6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = ip6.e(i, spannableString);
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
        cf2 cf2Var = new cf2(this, spannableString, (byte) 29);
        fs8 fs8Var = tk2.a;
        if (str2.length() == spannableString.length()) {
            String b = fs8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                tk2.a.e(str2, b, new y72(spannableString, cf2Var, (byte) 7));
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
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        if (this.c == null) {
            return -1;
        }
        int M = pm.M(16.0f);
        return qp8.i(this.a, 18.0f, this.c.m() + M);
    }

    @Override
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = pm.M(16.0f);
        return qp8.D(this.a, 18.0f, this.c.n() + M);
    }

    @Override
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = pm.M(16.0f);
        return qp8.D(this.a, 18.0f, this.c.o() + M);
    }

    public int getMinWidth() {
        return qp8.a(this);
    }

    @Override
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        StaticLayout staticLayout;
        int i;
        llc llcVar = this.f;
        if (llcVar != null) {
            int i2 = 0;
            if (llcVar.diff) {
                gx gxVar = this.c;
                if (gxVar != null && (staticLayout = gxVar.d) != null) {
                    CharSequence text = staticLayout.getText();
                    int top = this.e.getTop() + this.d.getTop();
                    int lineCount = staticLayout.getLineCount();
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        int e = ip6.e(staticLayout.getLineStart(i3), text);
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
            if (llcVar.continuesPrev) {
                M = 0.0f;
            } else {
                M = pm.M(8.0f);
            }
            float f = M;
            float measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!this.f.continuesNext) {
                i2 = pm.M(8.0f);
            }
            canvas.drawRect(0.0f, f, measuredWidth2, measuredHeight - i2, l.u1);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        gx gxVar = this.c;
        if (gxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754866, l.g(this.a, this.b, gxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        mw mwVar = this.d;
        mwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, mwVar.getMeasuredHeight());
    }

    public void setBlock(llc llcVar) {
        int i;
        int M;
        int M2;
        int M3;
        iy iyVar;
        this.h = null;
        this.f = llcVar;
        this.n = true;
        int i2 = 0;
        if (llcVar.diff && (iyVar = this.b) != null) {
            i = iyVar.L;
        } else {
            i = 0;
        }
        mw mwVar = this.d;
        mwVar.setScrollX(i);
        this.n = false;
        mwVar.setHorizontalScrollBarEnabled(!llcVar.diff);
        if (llcVar.continuesPrev) {
            M = 0;
        } else {
            M = pm.M(8.0f);
        }
        if (llcVar.continuesNext) {
            M2 = 0;
        } else {
            M2 = pm.M(8.0f);
        }
        mwVar.setPadding(0, M, 0, M2);
        bd bdVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bdVar.getLayoutParams();
        if (llcVar.continuesPrev) {
            M3 = 0;
        } else {
            M3 = pm.M(12.0f);
        }
        marginLayoutParams.topMargin = M3;
        if (!llcVar.continuesNext) {
            i2 = pm.M(12.0f);
        }
        marginLayoutParams.bottomMargin = i2;
        bdVar.requestLayout();
    }
}
