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
import org.telegram.ui.l;
public final class pw extends FrameLayout implements xje, mx {
    public final mp5 a;
    public final my b;
    public kx c;
    public final nw d;
    public final ow e;
    public TL_iv.pageBlockPreformatted f;
    public CharSequence h;
    public boolean n;
    public int r;
    public final Paint s;

    public pw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.s = new Paint();
        this.a = mp5Var;
        this.b = myVar;
        nw nwVar = new nw(this, activity, mp5Var);
        this.d = nwVar;
        nwVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        addView(nwVar, euh.c(-2.0f, -1));
        ow owVar = new ow(this, activity, mp5Var, myVar);
        this.e = owVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        int M = nm.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        int M2 = nm.M(12.0f);
        layoutParams.bottomMargin = M2;
        layoutParams.topMargin = M2;
        ex7.i(owVar);
        nwVar.addView(owVar, layoutParams);
        nwVar.setOnScrollChangeListener(new mw(mp5Var, (byte) 0));
        setWillNotDraw(false);
    }

    private static void setDiffMarkerSpans(SpannableString spannableString) {
        int i = 0;
        while (i <= spannableString.length()) {
            int indexOf = TextUtils.indexOf((CharSequence) spannableString, '\n', i);
            if (indexOf < 0) {
                indexOf = spannableString.length();
            }
            int e = dt6.e(i, spannableString);
            if (e != 1) {
                if (e != 2) {
                    if (e == 3 && indexOf > i) {
                        spannableString.setSpan(new zl2(6), i, indexOf, 33);
                    }
                } else {
                    spannableString.setSpan(new zl2(20), i, i + 1, 33);
                }
            } else {
                spannableString.setSpan(new zl2(19), i, i + 1, 33);
            }
            i = indexOf + 1;
        }
    }

    public final SpannableString a(CharSequence charSequence, String str) {
        char c;
        SpannableString spannableString = new SpannableString(charSequence);
        setDiffMarkerSpans(spannableString);
        Pattern pattern = dt6.a;
        char[] cArr = new char[spannableString.length()];
        int i = 0;
        for (int i2 = 0; i2 <= spannableString.length(); i2++) {
            if (i2 >= spannableString.length() || spannableString.charAt(i2) == '\n') {
                int e = dt6.e(i, spannableString);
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
        pg2 pg2Var = new pg2(this, spannableString, (byte) 29);
        ex8 ex8Var = gm2.a;
        if (str2.length() == spannableString.length()) {
            String b = ex8.b(str);
            if (!b.isEmpty() && !str2.isEmpty()) {
                gm2.a.e(str2, b, new f92(spannableString, pg2Var, (byte) 7));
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
        int M = nm.M(16.0f);
        return nu8.i(this.a, 18.0f, this.c.m() + M);
    }

    @Override
    public int getBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = nm.M(16.0f);
        return nu8.D(this.a, 18.0f, this.c.n() + M);
    }

    @Override
    public int getLastLineBoundRight() {
        if (this.c == null) {
            return -1;
        }
        int M = nm.M(16.0f);
        return nu8.D(this.a, 18.0f, this.c.o() + M);
    }

    public int getMinWidth() {
        return nu8.a(this);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
    }

    @Override
    public final void invalidate() {
        this.e.invalidate();
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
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
                kx kxVar = this.c;
                if (kxVar != null && (staticLayout = kxVar.d) != null) {
                    CharSequence text = staticLayout.getText();
                    int top = this.e.getTop() + this.d.getTop();
                    int lineCount = staticLayout.getLineCount();
                    for (int i3 = 0; i3 < lineCount; i3++) {
                        int e = dt6.e(staticLayout.getLineStart(i3), text);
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
                M = nm.M(8.0f);
            }
            float f = M;
            float measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (!this.f.continuesNext) {
                i2 = nm.M(8.0f);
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
        kx kxVar = this.c;
        if (kxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(l.f(2131754866, l.g(this.a, this.b, kxVar)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        nw nwVar = this.d;
        nwVar.measure(makeMeasureSpec, 0);
        setMeasuredDimension(size, nwVar.getMeasuredHeight());
    }

    public void setBlock(TL_iv.pageBlockPreformatted pageblockpreformatted) {
        int i;
        int M;
        int M2;
        int M3;
        my myVar;
        this.h = null;
        this.f = pageblockpreformatted;
        this.n = true;
        int i2 = 0;
        if (pageblockpreformatted.diff && (myVar = this.b) != null) {
            i = myVar.L;
        } else {
            i = 0;
        }
        nw nwVar = this.d;
        nwVar.setScrollX(i);
        this.n = false;
        nwVar.setHorizontalScrollBarEnabled(!pageblockpreformatted.diff);
        if (pageblockpreformatted.continuesPrev) {
            M = 0;
        } else {
            M = nm.M(8.0f);
        }
        if (pageblockpreformatted.continuesNext) {
            M2 = 0;
        } else {
            M2 = nm.M(8.0f);
        }
        nwVar.setPadding(0, M, 0, M2);
        ow owVar = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) owVar.getLayoutParams();
        if (pageblockpreformatted.continuesPrev) {
            M3 = 0;
        } else {
            M3 = nm.M(12.0f);
        }
        marginLayoutParams.topMargin = M3;
        if (!pageblockpreformatted.continuesNext) {
            i2 = nm.M(12.0f);
        }
        marginLayoutParams.bottomMargin = i2;
        owVar.requestLayout();
    }
}
