package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rf6 extends o9a {
    public final byte d;
    public final View e;

    public rf6(View view, byte b) {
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
                q9a q9aVar = ((tf6) this.e).h;
                float f = min / 100.0f;
                q9aVar.y.l(true, f);
                q9aVar.setProgress(f);
                return;
            case 1:
                if (((sn8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((sn8) this.e).s.g8 - 1, min))) != ((sn8) this.e).s.f8) {
                    sn8 sn8Var = (sn8) this.e;
                    sn8Var.r = sn8Var.s.f8;
                    ((sn8) this.e).s.f8 = max;
                    ((sn8) this.e).s.O();
                    ((sn8) this.e).invalidate();
                    int i2 = ((sn8) this.e).s.f8;
                    sn8 sn8Var2 = (sn8) this.e;
                    if (i2 != sn8Var2.r) {
                        sn8Var2.s.y1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((rya) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(wi6.M0(2131754730, "AccDescrVideoQuality"));
                if (((sn8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((sn8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((sn8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((sn8) this.e).h);
                sb.append(" – ");
                sb.append(((sn8) this.e).n);
                return sb.toString();
            case 2:
                rya ryaVar = (rya) this.e;
                int i = ryaVar.J;
                String[] strArr = ryaVar.G;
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
                return Math.max(0, ((sn8) this.e).s.g8 - 1);
            default:
                return ((rya) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return nf6.c();
            case 1:
                return ((sn8) this.e).s.f8;
            default:
                return ((rya) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(wi6.M0(2131748537, null));
                sb.append(", ");
                int c = nf6.c();
                if (c <= 0) {
                    sb.append(wi6.M0(2131748545, null));
                } else if (c >= 100) {
                    sb.append(wi6.M0(2131748544, null));
                } else {
                    sb.append(wi6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((tf6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
