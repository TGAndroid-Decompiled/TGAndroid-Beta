package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ej7 extends FrameLayout implements a38, hrd {
    public static final bj7 n;
    public static final bj7 r;
    public final int a;
    public final vg0 b;
    public final i5b c;
    public final TextView d;
    public final je0 e;
    public final klb f;
    public TLObject h;

    static {
        int i = ord.s6;
        n = new bj7(2131232249, i);
        r = new bj7(2131231952, i);
    }

    public ej7(Context context) {
        super(context);
        int i;
        this.a = mfe.w0;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setEllipsizeByGradient(!qo6.a0);
        i5bVar.setImportantForAccessibility(2);
        qsd.W(i5bVar, ord.y8, null);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        this.f = new klb(this);
        i5bVar.setDrawablePadding(an.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        qsd.X(textView, ord.s6, null);
        textView.setGravity(qo6.a0 ? 5 : 3);
        if (qo6.a0) {
            addView(vg0Var, tzg.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(i5bVar, tzg.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, tzg.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(vg0Var, tzg.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(i5bVar, tzg.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, tzg.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        bj7 bj7Var;
        this.h = tLObject;
        nn a = this.f.a(tLObject, ord.v0(null, ord.t9, false), false);
        i5b i5bVar = this.c;
        i5bVar.i(a);
        if (tLObject != null) {
            je0 je0Var = this.e;
            je0Var.o(tLObject);
            this.b.m(oz5.m(this.a, 1, tLObject), "50_50", je0Var, tLObject);
            i5bVar.l(b03.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            i5bVar.setTranslationY(an.M(9.0f));
            return;
        }
        if (z) {
            bj7Var = r;
        } else {
            bj7Var = n;
        }
        textView.setText(TextUtils.concat(bj7Var.a(getContext(), null), qo6.O(i)));
        textView.setVisibility(0);
        i5bVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == e38.v5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, ord.v0(null, ord.t9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        e38.f(this.a).b(this, e38.v5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        e38.f(this.a).n(this, e38.v5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = qo6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = w50.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        klb klbVar = this.f;
        if (klbVar != null) {
            try {
                nn nnVar = klbVar.a;
                if (nnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int v0 = ord.v0(null, ord.t9, false);
                    Integer num = nnVar.J;
                    if (num != null && num.intValue() != v0) {
                        nnVar.k(Integer.valueOf(v0));
                        i5b i5bVar = this.c;
                        if (i5bVar != null) {
                            i5bVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
