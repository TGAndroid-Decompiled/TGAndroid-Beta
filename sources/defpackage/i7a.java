package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i7a extends f9 {
    public final j7a c;

    public i7a(j7a j7aVar, Context context, j63 j63Var) {
        super(context, j63Var, false);
        this.c = j7aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(fn2.f(0.18f, -16777216, -1));
        j7a j7aVar = this.c;
        r7a r7aVar = j7aVar.y;
        q7a q7aVar = r7aVar.F;
        if (q7aVar != null && q7aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (r7aVar.P.a) {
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
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, xd6.M0(i2, null), false, r7aVar.s);
        if (!r7aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final i7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i7a i7aVar = this.b;
                switch (b) {
                    case 0:
                        r7a r7aVar2 = i7aVar.c.y;
                        f7a f7aVar = r7aVar2.P;
                        if (!f7aVar.a) {
                            f7a f7aVar2 = r7aVar2.N;
                            if (f7aVar2 != null) {
                                f7aVar.a = true;
                                f7aVar2.a = true;
                            } else {
                                f7aVar.a = true;
                            }
                            r7aVar2.g(true);
                            r7aVar2.e();
                            r7aVar2.O.a(r7aVar2);
                        }
                        i7a i7aVar2 = r7aVar2.f;
                        if (i7aVar2 != null) {
                            i7aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r7a r7aVar3 = i7aVar.c.y;
                        f7a f7aVar3 = r7aVar3.P;
                        if (f7aVar3.a) {
                            f7a f7aVar4 = r7aVar3.N;
                            if (f7aVar4 != null) {
                                f7aVar3.a = false;
                                f7aVar4.a = false;
                            } else {
                                f7aVar3.a = false;
                            }
                            r7aVar3.g(true);
                            r7aVar3.e();
                            r7aVar3.O.a(r7aVar3);
                        }
                        i7a i7aVar3 = r7aVar3.f;
                        if (i7aVar3 != null) {
                            i7aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!r7aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, xd6.M0(2131745008, null), false, r7aVar.s);
        if (r7aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final i7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i7a i7aVar = this.b;
                switch (b) {
                    case 0:
                        r7a r7aVar2 = i7aVar.c.y;
                        f7a f7aVar = r7aVar2.P;
                        if (!f7aVar.a) {
                            f7a f7aVar2 = r7aVar2.N;
                            if (f7aVar2 != null) {
                                f7aVar.a = true;
                                f7aVar2.a = true;
                            } else {
                                f7aVar.a = true;
                            }
                            r7aVar2.g(true);
                            r7aVar2.e();
                            r7aVar2.O.a(r7aVar2);
                        }
                        i7a i7aVar2 = r7aVar2.f;
                        if (i7aVar2 != null) {
                            i7aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r7a r7aVar3 = i7aVar.c.y;
                        f7a f7aVar3 = r7aVar3.P;
                        if (f7aVar3.a) {
                            f7a f7aVar4 = r7aVar3.N;
                            if (f7aVar4 != null) {
                                f7aVar3.a = false;
                                f7aVar4.a = false;
                            } else {
                                f7aVar3.a = false;
                            }
                            r7aVar3.g(true);
                            r7aVar3.e();
                            r7aVar3.O.a(r7aVar3);
                        }
                        i7a i7aVar3 = r7aVar3.f;
                        if (i7aVar3 != null) {
                            i7aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(xrb.H8, r7aVar.s, j7aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, rwe.o(-1, 8));
        if (z) {
            i4 = 2131744148;
        } else {
            i4 = 2131744091;
        }
        String M0 = xd6.M0(i4, null);
        j63 j63Var = r7aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        vsb.X(textView, xrb.j5, j63Var);
        textView.setPadding(hl.M(13.0f), hl.M(8.0f), hl.M(13.0f), hl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(hl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, rwe.o(-1, -2));
    }
}
