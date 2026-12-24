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
public final class dw extends FrameLayout implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public final bw d;
    public final cw e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public dw(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.s = new Paint();
        this.a = up5Var;
        this.b = ayVar;
        bw bwVar = new bw(this, activity, up5Var);
        this.d = bwVar;
        bwVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        addView(bwVar, o6f.c(-2.0f, -1));
        cw cwVar = new cw(this, activity, up5Var, ayVar);
        this.e = cwVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = bm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = bm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        xw7.i(cwVar);
        bwVar.addView(cwVar, layoutParams);
        bwVar.setOnScrollChangeListener(new aw(up5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = zs6.e(i, spannableString);
            if (e != 1) {
                if (e != 2) {
                    if (e == 3 && indexOf > i) {
                        spannableString.setSpan(new pm2(6), i, indexOf, 33);
                    }
                } else {
                    spannableString.setSpan(new pm2(20), i, i + 1, 33);
                }
            } else {
                spannableString.setSpan(new pm2(19), i, i + 1, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        char c;
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = zs6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = zs6.e(i, spannableString);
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
        ch2 ch2Var = new ch2(this, spannableString, (byte) 28);
        mx8 mx8Var = wm2.a;
        if (str2.length() == spannableString.length()) {
            String b = mx8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                wm2.a.e(str2, b, new g92(spannableString, ch2Var, (byte) 7));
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
        int M = bm.M(16.0f);
        return vu8.i(this.a, 18.0f, this.c.m() + M);
    }

    @Override
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = bm.M(16.0f);
        return vu8.D(this.a, 18.0f, this.c.n() + M);
    }

    @Override
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = bm.M(16.0f);
        return vu8.D(this.a, 18.0f, this.c.o() + M);
    }

    public int getMinWidth() {
        return vu8.a(this);
    }

    @Override
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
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
                yw ywVar = this.c;
                if (ywVar != null && (staticLayout = ywVar.d) != null) {
                    CharSequence text = staticLayout.getText();
                    int top = this.e.getTop() + this.d.getTop();
                    int lineCount = staticLayout.getLineCount();
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        int e = zs6.e(staticLayout.getLineStart(i3), text);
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
                M = bm.M(8.0f);
            }
            float f = M;
            float measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!this.f.continuesNext) {
                i2 = bm.M(8.0f);
            }
            canvas.drawRect(0.0f, f, measuredWidth2, measuredHeight - i2, o.r1);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754866, o.g(this.a, this.b, ywVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        bw bwVar = this.d;
        bwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, bwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        int i;
        int M;
        int M2;
        int M3;
        ay ayVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i2 = 0;
        if (pageblockpreformatted.diff && (ayVar = this.b) != null) {
            i = ayVar.I;
        } else {
            i = 0;
        }
        bw bwVar = this.d;
        bwVar.setScrollX(i);
        this.n = false;
        bwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        if (pageblockpreformatted.continuesPrev) {
            M = 0;
        } else {
            M = bm.M(8.0f);
        }
        if (pageblockpreformatted.continuesNext) {
            M2 = 0;
        } else {
            M2 = bm.M(8.0f);
        }
        bwVar.setPadding(0, M, 0, M2);
        cw cwVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cwVar.getLayoutParams();
        if (pageblockpreformatted.continuesPrev) {
            M3 = 0;
        } else {
            M3 = bm.M(12.0f);
        }
        marginLayoutParams.topMargin = M3;
        if (!pageblockpreformatted.continuesNext) {
            i2 = bm.M(12.0f);
        }
        marginLayoutParams.bottomMargin = i2;
        cwVar.requestLayout();
    }
}
