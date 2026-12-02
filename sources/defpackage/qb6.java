package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class qb6 extends n3a {
    public final byte d;
    public final View e;

    public qb6(View view, byte b) {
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
                p3a p3aVar = ((sb6) this.e).h;
                float f = min / 100.0f;
                p3aVar.y.n(true, f);
                p3aVar.setProgress(f);
                return;
            case 1:
                if (((th8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((th8) this.e).s.f8 - 1, min))) != ((th8) this.e).s.e8) {
                    th8 th8Var = (th8) this.e;
                    th8Var.r = th8Var.s.e8;
                    ((th8) this.e).s.e8 = max;
                    ((th8) this.e).s.O();
                    ((th8) this.e).invalidate();
                    int i2 = ((th8) this.e).s.e8;
                    th8 th8Var2 = (th8) this.e;
                    if (i2 != th8Var2.r) {
                        th8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((zra) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ue6.M0(2131754730, "AccDescrVideoQuality"));
                if (((th8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((th8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((th8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((th8) this.e).h);
                sb.append(" – ");
                sb.append(((th8) this.e).n);
                return sb.toString();
            case 2:
                zra zraVar = (zra) this.e;
                int i = zraVar.J;
                String[] strArr = zraVar.G;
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
                return Math.max(0, ((th8) this.e).s.f8 - 1);
            default:
                return ((zra) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return mb6.c();
            case 1:
                return ((th8) this.e).s.e8;
            default:
                return ((zra) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ue6.M0(2131748611, null));
                sb.append(", ");
                int c = mb6.c();
                if (c <= 0) {
                    sb.append(ue6.M0(2131748619, null));
                } else if (c >= 100) {
                    sb.append(ue6.M0(2131748618, null));
                } else {
                    sb.append(ue6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((sb6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
