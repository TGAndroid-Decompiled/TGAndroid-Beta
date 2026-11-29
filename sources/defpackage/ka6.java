package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ka6 extends l1a {
    public final byte d;
    public final View e;

    public ka6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override
    public final boolean a() {
        if (i() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        if (i() < h()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                n1a n1aVar = ((ma6) this.e).h;
                float f = min / 100.0f;
                n1aVar.y.o(true, f);
                n1aVar.setProgress(f);
                return;
            case 1:
                if (((qf8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((qf8) this.e).s.f8 - 1, min))) != ((qf8) this.e).s.e8) {
                    qf8 qf8Var = (qf8) this.e;
                    qf8Var.r = qf8Var.s.e8;
                    ((qf8) this.e).s.e8 = max;
                    ((qf8) this.e).s.N();
                    ((qf8) this.e).invalidate();
                    int i2 = ((qf8) this.e).s.e8;
                    qf8 qf8Var2 = (qf8) this.e;
                    if (i2 != qf8Var2.r) {
                        qf8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((upa) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(nd6.M0(2131754730, "AccDescrVideoQuality"));
                if (((qf8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((qf8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((qf8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((qf8) this.e).h);
                sb.append(" – ");
                sb.append(((qf8) this.e).n);
                return sb.toString();
            case 2:
                upa upaVar = (upa) this.e;
                int i = upaVar.J;
                String[] strArr = upaVar.G;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                return;
            default:
                super.e(view, accessibilityNodeInfo);
                return;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((qf8) this.e).s.f8 - 1);
            default:
                return ((upa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ga6.c();
            case 1:
                return ((qf8) this.e).s.e8;
            default:
                return ((upa) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(nd6.M0(2131748590, null));
                sb.append(", ");
                int c = ga6.c();
                if (c <= 0) {
                    sb.append(nd6.M0(2131748598, null));
                } else if (c >= 100) {
                    sb.append(nd6.M0(2131748597, null));
                } else {
                    sb.append(nd6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ma6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
