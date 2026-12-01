package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i8a extends f9 {
    public final j8a c;

    public i8a(j8a j8aVar, Context context, d73 d73Var) {
        super(context, d73Var, false);
        this.c = j8aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(yn2.f(0.18f, -16777216, -1));
        j8a j8aVar = this.c;
        r8a r8aVar = j8aVar.y;
        q8a q8aVar = r8aVar.F;
        if (q8aVar != null && q8aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (r8aVar.P.a) {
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
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ue6.M0(i2, null), false, r8aVar.s);
        if (!r8aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final i8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i8a i8aVar = this.b;
                switch (b) {
                    case 0:
                        r8a r8aVar2 = i8aVar.c.y;
                        f8a f8aVar = r8aVar2.P;
                        if (!f8aVar.a) {
                            f8a f8aVar2 = r8aVar2.N;
                            if (f8aVar2 != null) {
                                f8aVar.a = true;
                                f8aVar2.a = true;
                            } else {
                                f8aVar.a = true;
                            }
                            r8aVar2.g(true);
                            r8aVar2.e();
                            r8aVar2.O.a(r8aVar2);
                        }
                        i8a i8aVar2 = r8aVar2.f;
                        if (i8aVar2 != null) {
                            i8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r8a r8aVar3 = i8aVar.c.y;
                        f8a f8aVar3 = r8aVar3.P;
                        if (f8aVar3.a) {
                            f8a f8aVar4 = r8aVar3.N;
                            if (f8aVar4 != null) {
                                f8aVar3.a = false;
                                f8aVar4.a = false;
                            } else {
                                f8aVar3.a = false;
                            }
                            r8aVar3.g(true);
                            r8aVar3.e();
                            r8aVar3.O.a(r8aVar3);
                        }
                        i8a i8aVar3 = r8aVar3.f;
                        if (i8aVar3 != null) {
                            i8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!r8aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ue6.M0(2131745008, null), false, r8aVar.s);
        if (r8aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final i8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i8a i8aVar = this.b;
                switch (b) {
                    case 0:
                        r8a r8aVar2 = i8aVar.c.y;
                        f8a f8aVar = r8aVar2.P;
                        if (!f8aVar.a) {
                            f8a f8aVar2 = r8aVar2.N;
                            if (f8aVar2 != null) {
                                f8aVar.a = true;
                                f8aVar2.a = true;
                            } else {
                                f8aVar.a = true;
                            }
                            r8aVar2.g(true);
                            r8aVar2.e();
                            r8aVar2.O.a(r8aVar2);
                        }
                        i8a i8aVar2 = r8aVar2.f;
                        if (i8aVar2 != null) {
                            i8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        r8a r8aVar3 = i8aVar.c.y;
                        f8a f8aVar3 = r8aVar3.P;
                        if (f8aVar3.a) {
                            f8a f8aVar4 = r8aVar3.N;
                            if (f8aVar4 != null) {
                                f8aVar3.a = false;
                                f8aVar4.a = false;
                            } else {
                                f8aVar3.a = false;
                            }
                            r8aVar3.g(true);
                            r8aVar3.e();
                            r8aVar3.O.a(r8aVar3);
                        }
                        i8a i8aVar3 = r8aVar3.f;
                        if (i8aVar3 != null) {
                            i8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(zsb.H8, r8aVar.s, j8aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, rxe.o(-1, 8));
        if (z) {
            i4 = 2131744148;
        } else {
            i4 = 2131744091;
        }
        String M0 = ue6.M0(i4, null);
        d73 d73Var = r8aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        xtb.X(textView, zsb.j5, d73Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, rxe.o(-1, -2));
    }
}
