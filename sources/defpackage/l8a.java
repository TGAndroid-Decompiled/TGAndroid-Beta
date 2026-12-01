package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class l8a extends f9 {
    public final m8a c;

    public l8a(m8a m8aVar, Context context, d73 d73Var) {
        super(context, d73Var, false);
        this.c = m8aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(yn2.f(0.18f, -16777216, -1));
        m8a m8aVar = this.c;
        u8a u8aVar = m8aVar.y;
        t8a t8aVar = u8aVar.F;
        if (t8aVar != null && t8aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (u8aVar.P.a) {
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
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ve6.M0(i2, null), false, u8aVar.s);
        if (!u8aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final l8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l8a l8aVar = this.b;
                switch (b) {
                    case 0:
                        u8a u8aVar2 = l8aVar.c.y;
                        i8a i8aVar = u8aVar2.P;
                        if (!i8aVar.a) {
                            i8a i8aVar2 = u8aVar2.N;
                            if (i8aVar2 != null) {
                                i8aVar.a = true;
                                i8aVar2.a = true;
                            } else {
                                i8aVar.a = true;
                            }
                            u8aVar2.g(true);
                            u8aVar2.e();
                            u8aVar2.O.a(u8aVar2);
                        }
                        l8a l8aVar2 = u8aVar2.f;
                        if (l8aVar2 != null) {
                            l8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        u8a u8aVar3 = l8aVar.c.y;
                        i8a i8aVar3 = u8aVar3.P;
                        if (i8aVar3.a) {
                            i8a i8aVar4 = u8aVar3.N;
                            if (i8aVar4 != null) {
                                i8aVar3.a = false;
                                i8aVar4.a = false;
                            } else {
                                i8aVar3.a = false;
                            }
                            u8aVar3.g(true);
                            u8aVar3.e();
                            u8aVar3.O.a(u8aVar3);
                        }
                        l8a l8aVar3 = u8aVar3.f;
                        if (l8aVar3 != null) {
                            l8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!u8aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ve6.M0(2131745008, null), false, u8aVar.s);
        if (u8aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final l8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l8a l8aVar = this.b;
                switch (b) {
                    case 0:
                        u8a u8aVar2 = l8aVar.c.y;
                        i8a i8aVar = u8aVar2.P;
                        if (!i8aVar.a) {
                            i8a i8aVar2 = u8aVar2.N;
                            if (i8aVar2 != null) {
                                i8aVar.a = true;
                                i8aVar2.a = true;
                            } else {
                                i8aVar.a = true;
                            }
                            u8aVar2.g(true);
                            u8aVar2.e();
                            u8aVar2.O.a(u8aVar2);
                        }
                        l8a l8aVar2 = u8aVar2.f;
                        if (l8aVar2 != null) {
                            l8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        u8a u8aVar3 = l8aVar.c.y;
                        i8a i8aVar3 = u8aVar3.P;
                        if (i8aVar3.a) {
                            i8a i8aVar4 = u8aVar3.N;
                            if (i8aVar4 != null) {
                                i8aVar3.a = false;
                                i8aVar4.a = false;
                            } else {
                                i8aVar3.a = false;
                            }
                            u8aVar3.g(true);
                            u8aVar3.e();
                            u8aVar3.O.a(u8aVar3);
                        }
                        l8a l8aVar3 = u8aVar3.f;
                        if (l8aVar3 != null) {
                            l8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(ctb.H8, u8aVar.s, m8aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, uxe.o(-1, 8));
        if (z) {
            i4 = 2131744148;
        } else {
            i4 = 2131744091;
        }
        String M0 = ve6.M0(i4, null);
        d73 d73Var = u8aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        aub.X(textView, ctb.j5, d73Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, uxe.o(-1, -2));
    }
}
