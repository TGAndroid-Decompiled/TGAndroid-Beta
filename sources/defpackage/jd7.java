package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class jd7 extends FrameLayout implements ax7, rle {
    public static final gd7 n;
    public static final gd7 r;
    public final int a;
    public final cg0 b;
    public final bwa c;
    public final TextView d;
    public final sd0 e;
    public final wbb f;
    public TLObject h;

    static {
        int i = yle.s6;
        n = new gd7(2131232249, i);
        r = new gd7(2131231952, i);
    }

    public jd7(Context context) {
        super(context);
        int i;
        this.a = t9f.w0;
        this.e = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setEllipsizeByGradient(!fj6.a0);
        bwaVar.setImportantForAccessibility(2);
        ane.W(bwaVar, yle.y8, null);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bwaVar.setGravity(i);
        this.f = new wbb(this);
        bwaVar.setDrawablePadding(nm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        ane.X(textView, yle.s6, null);
        textView.setGravity(fj6.a0 ? 5 : 3);
        if (fj6.a0) {
            addView(cg0Var, euh.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(bwaVar, euh.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, euh.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(cg0Var, euh.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(bwaVar, euh.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, euh.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        gd7 gd7Var;
        this.h = tLObject;
        an b = this.f.b(tLObject, yle.v0(null, yle.t9, false), false);
        bwa bwaVar = this.c;
        bwaVar.i(b);
        if (tLObject != null) {
            sd0 sd0Var = this.e;
            sd0Var.q(tLObject);
            this.b.m(au5.m(this.a, 1, tLObject), "50_50", sd0Var, tLObject);
            bwaVar.l(jx2.p(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            bwaVar.setTranslationY(nm.M(9.0f));
            return;
        }
        if (z) {
            gd7Var = r;
        } else {
            gd7Var = n;
        }
        textView.setText(TextUtils.concat(gd7Var.a(getContext(), null), fj6.O(i)));
        textView.setVisibility(0);
        bwaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k2d k2dVar;
        if (i == ex7.v5) {
            k2d k2dVar2 = (k2d) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof k2d) {
                k2dVar = (k2d) tLObject;
            } else {
                k2dVar = null;
            }
            if (k2dVar != null && k2dVar2 != null && k2dVar.id == k2dVar2.id) {
                this.h = k2dVar2;
                this.c.i(this.f.b(k2dVar2, yle.v0(null, yle.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ex7.f(this.a).b(this, ex7.v5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ex7.f(this.a).n(this, ex7.v5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = fj6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = h50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        wbb wbbVar = this.f;
        if (wbbVar != null) {
            try {
                an anVar = wbbVar.a;
                if (anVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = yle.v0(null, yle.t9, false);
                    Integer num = anVar.J;
                    if (num != null && num.intValue() != v0) {
                        anVar.k(Integer.valueOf(v0));
                        bwa bwaVar = this.c;
                        if (bwaVar != null) {
                            bwaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
