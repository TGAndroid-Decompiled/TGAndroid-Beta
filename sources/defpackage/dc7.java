package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class dc7 extends FrameLayout implements uv7, tie {
    public static final ac7 n;
    public static final ac7 r;
    public final int a;
    public final cg0 b;
    public final hua c;
    public final TextView d;
    public final sd0 e;
    public final dab f;
    public TLObject h;

    static {
        int i = aje.s6;
        n = new ac7(2131232249, i);
        r = new ac7(2131231952, i);
    }

    public dc7(Context context) {
        super(context);
        int i;
        this.a = b6f.w0;
        this.e = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        huaVar.setTextSize(16);
        huaVar.setEllipsizeByGradient(!ki6.a0);
        huaVar.setImportantForAccessibility(2);
        cke.W(huaVar, aje.y8, null);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        huaVar.setGravity(i);
        this.f = new dab(this);
        huaVar.setDrawablePadding(nm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        cke.X(textView, aje.s6, null);
        textView.setGravity(ki6.a0 ? 5 : 3);
        if (ki6.a0) {
            addView(cg0Var, nqh.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(huaVar, nqh.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, nqh.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(cg0Var, nqh.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(huaVar, nqh.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, nqh.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        ac7 ac7Var;
        this.h = tLObject;
        an b = this.f.b(tLObject, aje.v0(null, aje.t9, false), false);
        hua huaVar = this.c;
        huaVar.i(b);
        if (tLObject != null) {
            sd0 sd0Var = this.e;
            sd0Var.q(tLObject);
            this.b.m(yt5.m(this.a, 1, tLObject), "50_50", sd0Var, tLObject);
            huaVar.l(hx2.p(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            huaVar.setTranslationY(nm.M(9.0f));
            return;
        }
        if (z) {
            ac7Var = r;
        } else {
            ac7Var = n;
        }
        textView.setText(TextUtils.concat(ac7Var.a(getContext(), null), ki6.O(i)));
        textView.setVisibility(0);
        huaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qzc qzcVar;
        if (i == yv7.v5) {
            qzc qzcVar2 = (qzc) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof qzc) {
                qzcVar = (qzc) tLObject;
            } else {
                qzcVar = null;
            }
            if (qzcVar != null && qzcVar2 != null && qzcVar.id == qzcVar2.id) {
                this.h = qzcVar2;
                this.c.i(this.f.b(qzcVar2, aje.v0(null, aje.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        yv7.f(this.a).b(this, yv7.v5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        yv7.f(this.a).n(this, yv7.v5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ki6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        dab dabVar = this.f;
        if (dabVar != null) {
            try {
                an anVar = dabVar.a;
                if (anVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = aje.v0(null, aje.t9, false);
                    Integer num = anVar.J;
                    if (num != null && num.intValue() != v0) {
                        anVar.k(Integer.valueOf(v0));
                        hua huaVar = this.c;
                        if (huaVar != null) {
                            huaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
