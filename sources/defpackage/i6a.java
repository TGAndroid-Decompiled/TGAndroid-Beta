package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i6a extends f9 {
    public final j6a c;

    public i6a(j6a j6aVar, Context context, f73 f73Var) {
        super(context, f73Var, false);
        this.c = j6aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(co2.f(0.18f, -16777216, -1));
        j6a j6aVar = this.c;
        r6a r6aVar = j6aVar.y;
        q6a q6aVar = r6aVar.F;
        if (q6aVar != null && q6aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231927;
        } else if (r6aVar.P.a) {
            i = 2131231922;
        } else {
            i = 2131231921;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744985;
        } else {
            i2 = 2131744986;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, nd6.M0(i2, null), false, r6aVar.s);
        if (!r6aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final i6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i6a i6aVar = this.b;
                switch (b) {
                    case 0:
                        r6a r6aVar2 = i6aVar.c.y;
                        f6a f6aVar = r6aVar2.P;
                        if (!f6aVar.a) {
                            f6a f6aVar2 = r6aVar2.N;
                            if (f6aVar2 != null) {
                                f6aVar.a = true;
                                f6aVar2.a = true;
                            } else {
                                f6aVar.a = true;
                            }
                            r6aVar2.g(true);
                            r6aVar2.e();
                            r6aVar2.O.a(r6aVar2);
                        }
                        i6a i6aVar2 = r6aVar2.f;
                        if (i6aVar2 != null) {
                            i6aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r6a r6aVar3 = i6aVar.c.y;
                        f6a f6aVar3 = r6aVar3.P;
                        if (f6aVar3.a) {
                            f6a f6aVar4 = r6aVar3.N;
                            if (f6aVar4 != null) {
                                f6aVar3.a = false;
                                f6aVar4.a = false;
                            } else {
                                f6aVar3.a = false;
                            }
                            r6aVar3.g(true);
                            r6aVar3.e();
                            r6aVar3.O.a(r6aVar3);
                        }
                        i6a i6aVar3 = r6aVar3.f;
                        if (i6aVar3 != null) {
                            i6aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!r6aVar.P.a) {
            i3 = 2131231925;
        } else {
            i3 = 2131231924;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, nd6.M0(2131744984, null), false, r6aVar.s);
        if (r6aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final i6a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i6a i6aVar = this.b;
                switch (b) {
                    case 0:
                        r6a r6aVar2 = i6aVar.c.y;
                        f6a f6aVar = r6aVar2.P;
                        if (!f6aVar.a) {
                            f6a f6aVar2 = r6aVar2.N;
                            if (f6aVar2 != null) {
                                f6aVar.a = true;
                                f6aVar2.a = true;
                            } else {
                                f6aVar.a = true;
                            }
                            r6aVar2.g(true);
                            r6aVar2.e();
                            r6aVar2.O.a(r6aVar2);
                        }
                        i6a i6aVar2 = r6aVar2.f;
                        if (i6aVar2 != null) {
                            i6aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r6a r6aVar3 = i6aVar.c.y;
                        f6a f6aVar3 = r6aVar3.P;
                        if (f6aVar3.a) {
                            f6a f6aVar4 = r6aVar3.N;
                            if (f6aVar4 != null) {
                                f6aVar3.a = false;
                                f6aVar4.a = false;
                            } else {
                                f6aVar3.a = false;
                            }
                            r6aVar3.g(true);
                            r6aVar3.e();
                            r6aVar3.O.a(r6aVar3);
                        }
                        i6a i6aVar3 = r6aVar3.f;
                        if (i6aVar3 != null) {
                            i6aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(brb.H8, r6aVar.s, j6aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, dve.o(-1, 8));
        if (z) {
            i4 = 2131744124;
        } else {
            i4 = 2131744067;
        }
        String M0 = nd6.M0(i4, null);
        f73 f73Var = r6aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        asb.X(textView, brb.j5, f73Var);
        textView.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(hm.L(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, dve.o(-1, -2));
    }
}
