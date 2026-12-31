package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class f97 extends FrameLayout implements ss7, tue {
    public static final c97 n;
    public static final c97 r;
    public final int a;
    public final wf0 b;
    public final kpa c;
    public final TextView d;
    public final nd0 e;
    public final k49 f;
    public TLObject h;

    static {
        int i = ave.s6;
        n = new c97(2131232249, i);
        r = new c97(2131231952, i);
    }

    public f97(Context context) {
        super(context);
        int i;
        this.a = zhf.w0;
        this.e = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(18.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setEllipsizeByGradient(!rf6.a0);
        kpaVar.setImportantForAccessibility(2);
        bwe.W(kpaVar, ave.y8, null);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        this.f = new k49(this);
        kpaVar.setDrawablePadding(pm.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        bwe.X(textView, ave.s6, null);
        textView.setGravity(rf6.a0 ? 5 : 3);
        if (rf6.a0) {
            addView(wf0Var, g2i.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(kpaVar, g2i.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, g2i.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(wf0Var, g2i.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(kpaVar, g2i.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, g2i.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        c97 c97Var;
        this.h = tLObject;
        cn y0 = this.f.y0(tLObject, ave.v0(null, ave.t9, false), false);
        kpa kpaVar = this.c;
        kpaVar.i(y0);
        if (tLObject != null) {
            nd0 nd0Var = this.e;
            nd0Var.q(tLObject);
            this.b.n(tq5.m(this.a, 1, tLObject), "50_50", nd0Var, tLObject);
            kpaVar.l(uv2.p(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            kpaVar.setTranslationY(pm.M(9.0f));
            return;
        }
        if (z) {
            c97Var = r;
        } else {
            c97Var = n;
        }
        textView.setText(TextUtils.concat(c97Var.a(getContext(), null), rf6.O(i)));
        textView.setVisibility(0);
        kpaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s8d s8dVar;
        if (i == ws7.v5) {
            s8d s8dVar2 = (s8d) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof s8d) {
                s8dVar = (s8d) tLObject;
            } else {
                s8dVar = null;
            }
            if (s8dVar != null && s8dVar2 != null && s8dVar.id == s8dVar2.id) {
                this.h = s8dVar2;
                this.c.i(this.f.y0(s8dVar2, ave.v0(null, ave.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.f.b).a();
        ws7.f(this.a).b(this, ws7.v5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((cn) this.f.b).b();
        ws7.f(this.a).n(this, ws7.v5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = rf6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = c50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        k49 k49Var = this.f;
        if (k49Var != null) {
            try {
                cn cnVar = (cn) k49Var.b;
                if (cnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = ave.v0(null, ave.t9, false);
                    Integer num = cnVar.J;
                    if (num != null && num.intValue() != v0) {
                        cnVar.k(Integer.valueOf(v0));
                        kpa kpaVar = this.c;
                        if (kpaVar != null) {
                            kpaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
