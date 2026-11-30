package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b6a extends f9 {
    public final c6a c;

    public b6a(c6a c6aVar, Context context, g63 g63Var) {
        super(context, g63Var, false);
        this.c = c6aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(en2.f(0.18f, -16777216, -1));
        c6a c6aVar = this.c;
        k6a k6aVar = c6aVar.y;
        j6a j6aVar = k6aVar.F;
        if (j6aVar != null && j6aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (k6aVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131745009;
        } else {
            i2 = 2131745010;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, sc6.M0(i2, null), false, k6aVar.s);
        if (!k6aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final b6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b6a b6aVar = this.b;
                switch (b) {
                    case 0:
                        k6a k6aVar2 = b6aVar.c.y;
                        y5a y5aVar = k6aVar2.P;
                        if (!y5aVar.a) {
                            y5a y5aVar2 = k6aVar2.N;
                            if (y5aVar2 != null) {
                                y5aVar.a = true;
                                y5aVar2.a = true;
                            } else {
                                y5aVar.a = true;
                            }
                            k6aVar2.g(true);
                            k6aVar2.e();
                            k6aVar2.O.a(k6aVar2);
                        }
                        b6a b6aVar2 = k6aVar2.f;
                        if (b6aVar2 != null) {
                            b6aVar2.a();
                            return;
                        }
                        return;
                    default:
                        k6a k6aVar3 = b6aVar.c.y;
                        y5a y5aVar3 = k6aVar3.P;
                        if (y5aVar3.a) {
                            y5a y5aVar4 = k6aVar3.N;
                            if (y5aVar4 != null) {
                                y5aVar3.a = false;
                                y5aVar4.a = false;
                            } else {
                                y5aVar3.a = false;
                            }
                            k6aVar3.g(true);
                            k6aVar3.e();
                            k6aVar3.O.a(k6aVar3);
                        }
                        b6a b6aVar3 = k6aVar3.f;
                        if (b6aVar3 != null) {
                            b6aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!k6aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, sc6.M0(2131745008, null), false, k6aVar.s);
        if (k6aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final b6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b6a b6aVar = this.b;
                switch (b) {
                    case 0:
                        k6a k6aVar2 = b6aVar.c.y;
                        y5a y5aVar = k6aVar2.P;
                        if (!y5aVar.a) {
                            y5a y5aVar2 = k6aVar2.N;
                            if (y5aVar2 != null) {
                                y5aVar.a = true;
                                y5aVar2.a = true;
                            } else {
                                y5aVar.a = true;
                            }
                            k6aVar2.g(true);
                            k6aVar2.e();
                            k6aVar2.O.a(k6aVar2);
                        }
                        b6a b6aVar2 = k6aVar2.f;
                        if (b6aVar2 != null) {
                            b6aVar2.a();
                            return;
                        }
                        return;
                    default:
                        k6a k6aVar3 = b6aVar.c.y;
                        y5a y5aVar3 = k6aVar3.P;
                        if (y5aVar3.a) {
                            y5a y5aVar4 = k6aVar3.N;
                            if (y5aVar4 != null) {
                                y5aVar3.a = false;
                                y5aVar4.a = false;
                            } else {
                                y5aVar3.a = false;
                            }
                            k6aVar3.g(true);
                            k6aVar3.e();
                            k6aVar3.O.a(k6aVar3);
                        }
                        b6a b6aVar3 = k6aVar3.f;
                        if (b6aVar3 != null) {
                            b6aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(pqb.H8, k6aVar.s, c6aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, que.o(-1, 8));
        if (z) {
            i4 = 2131744148;
        } else {
            i4 = 2131744091;
        }
        String M0 = sc6.M0(i4, null);
        g63 g63Var = k6aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        nrb.X(textView, pqb.j5, g63Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, que.o(-1, -2));
    }
}
