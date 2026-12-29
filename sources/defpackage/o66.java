package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
public final class o66 extends bh9 {
    public final byte c;
    public final Context d;
    public final boolean e;
    public final e f;

    public o66(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                int i = ci9Var.f;
                if (i != 0 && i != 4 && i != 5 && i != 2 && i != 7) {
                    return false;
                }
                return true;
            default:
                if (ci9Var.f != 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o66.b():int");
    }

    @Override
    public final int d(int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o66.d(int):int");
    }

    @Override
    public final void t(defpackage.ci9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o66.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        tma tmaVar;
        bm5 bm5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    switch (i) {
                        case 2:
                            tmaVar = new tie(context);
                            break;
                        case 3:
                            tmaVar = new bm5(context);
                            break;
                        case 4:
                        case 5:
                            tmaVar = new nke(context);
                            break;
                        case 6:
                            tmaVar = new fje(context);
                            break;
                        case 7:
                            pie pieVar = new pie(context);
                            pieVar.g(yle.D5, yle.A6);
                            pieVar.s = 64;
                            pieVar.x = (byte) 60;
                            pieVar.y = 20;
                            tmaVar = pieVar;
                            break;
                        default:
                            tmaVar = new tma(context, (y69) null);
                            break;
                    }
                } else {
                    ?? frameLayout = new FrameLayout(context);
                    frameLayout.e = 50;
                    frameLayout.n = (byte) 21;
                    TextView textView = new TextView(context);
                    frameLayout.a = textView;
                    ane.X(textView, yle.A6, null);
                    nu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    int i6 = 3;
                    if (fj6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = fj6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    int i7 = i3 | 48;
                    if (z) {
                        f = 21.0f;
                    } else {
                        f = 64.0f;
                    }
                    if (z) {
                        f2 = 64.0f;
                    } else {
                        f2 = 21.0f;
                    }
                    frameLayout.addView(textView, euh.d(-1, -1.0f, i7, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout.b = textView2;
                    ane.X(textView2, yle.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    if (fj6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    textView2.setGravity(i4);
                    textView2.setLines(1);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setPadding(0, 0, 0, 0);
                    textView2.setEllipsize(truncateAt);
                    boolean z2 = fj6.a0;
                    if (z2) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    int i8 = i5 | 48;
                    if (z2) {
                        f3 = 21.0f;
                    } else {
                        f3 = 64.0f;
                    }
                    if (z2) {
                        f4 = 64.0f;
                    } else {
                        f4 = 21.0f;
                    }
                    frameLayout.addView(textView2, euh.d(-2, -2.0f, i8, f3, 36.0f, f4, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout.c = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, null);
                    if (fj6.a0) {
                        i6 = 5;
                    }
                    frameLayout.addView(radioButton, euh.d(20, 20.0f, i6 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    frameLayout.h = fj6.a0;
                    frameLayout.setClipChildren(false);
                    tmaVar = frameLayout;
                }
                return new ci9(tmaVar);
            default:
                if (i != 0) {
                    if (i != 2) {
                        bm5Var = new tma(context, (y69) null);
                    } else {
                        bm5 bm5Var2 = new bm5(context);
                        bm5Var2.setText(fj6.M0(2131752047, null));
                        bm5Var = bm5Var2;
                    }
                } else {
                    bm5Var = new uie(context);
                }
                return new ci9(bm5Var);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                View view = ci9Var.a;
                if (view instanceof sje) {
                    ((sje) view).c();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
