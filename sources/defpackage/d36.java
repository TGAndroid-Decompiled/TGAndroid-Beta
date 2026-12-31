package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
public final class d36 extends qb9 {
    public final byte c;
    public final Context d;
    public final boolean e;
    public final e f;

    public d36(e eVar, Context context, boolean z, byte b) {
        this.c = b;
        this.f = eVar;
        this.d = context;
        this.e = z;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                int i = rc9Var.f;
                if (i != 0 && i != 4 && i != 5 && i != 2 && i != 7) {
                    return false;
                }
                return true;
            default:
                if (rc9Var.f != 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.b():int");
    }

    @Override
    public final int d(int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.d(int):int");
    }

    @Override
    public final void t(defpackage.rc9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        iga igaVar;
        xi5 xi5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    switch (i) {
                        case 2:
                            igaVar = new vre(context);
                            break;
                        case 3:
                            igaVar = new xi5(context);
                            break;
                        case 4:
                        case 5:
                            igaVar = new pte(context);
                            break;
                        case 6:
                            igaVar = new hse(context);
                            break;
                        case 7:
                            rre rreVar = new rre(context);
                            rreVar.g(ave.D5, ave.A6);
                            rreVar.s = 64;
                            rreVar.x = (byte) 60;
                            rreVar.y = 20;
                            igaVar = rreVar;
                            break;
                        default:
                            igaVar = new iga(context, (dd8) null);
                            break;
                    }
                } else {
                    ?? frameLayout = new FrameLayout(context);
                    frameLayout.e = 50;
                    frameLayout.n = (byte) 21;
                    TextView textView = new TextView(context);
                    frameLayout.a = textView;
                    bwe.X(textView, ave.A6, null);
                    qp8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    int i6 = 3;
                    if (rf6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    boolean z = rf6.a0;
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
                    frameLayout.addView(textView, g2i.d(-1, -1.0f, i7, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout.b = textView2;
                    bwe.X(textView2, ave.t6, null);
                    textView2.setTextSize(1, 13.0f);
                    if (rf6.a0) {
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
                    boolean z2 = rf6.a0;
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
                    frameLayout.addView(textView2, g2i.d(-2, -2.0f, i8, f3, 36.0f, f4, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout.c = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, null);
                    if (rf6.a0) {
                        i6 = 5;
                    }
                    frameLayout.addView(radioButton, g2i.d(20, 20.0f, i6 | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                    frameLayout.h = rf6.a0;
                    frameLayout.setClipChildren(false);
                    igaVar = frameLayout;
                }
                return new rc9(igaVar);
            default:
                if (i != 0) {
                    if (i != 2) {
                        xi5Var = new iga(context, (dd8) null);
                    } else {
                        xi5 xi5Var2 = new xi5(context);
                        xi5Var2.setText(rf6.M0(2131752047, null));
                        xi5Var = xi5Var2;
                    }
                } else {
                    xi5Var = new wre(context);
                }
                return new rc9(xi5Var);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                View view = rc9Var.a;
                if (view instanceof use) {
                    ((use) view).c();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
