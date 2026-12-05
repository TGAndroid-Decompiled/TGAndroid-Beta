package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class iaa extends g9 {
    public final jaa c;

    public iaa(jaa jaaVar, Context context, w73 w73Var) {
        super(context, w73Var, false);
        this.c = jaaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mo2.f(0.18f, -16777216, -1));
        jaa jaaVar = this.c;
        raa raaVar = jaaVar.y;
        qaa qaaVar = raaVar.F;
        if (qaaVar != null && qaaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (raaVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744961;
        } else {
            i2 = 2131744962;
        }
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ag6.M0(i2, null), false, raaVar.s);
        if (!raaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final iaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iaa iaaVar = this.b;
                switch (b) {
                    case 0:
                        raa raaVar2 = iaaVar.c.y;
                        faa faaVar = raaVar2.P;
                        if (!faaVar.a) {
                            faa faaVar2 = raaVar2.N;
                            if (faaVar2 != null) {
                                faaVar.a = true;
                                faaVar2.a = true;
                            } else {
                                faaVar.a = true;
                            }
                            raaVar2.g(true);
                            raaVar2.e();
                            raaVar2.O.a(raaVar2);
                        }
                        iaa iaaVar2 = raaVar2.f;
                        if (iaaVar2 != null) {
                            iaaVar2.a();
                            return;
                        }
                        return;
                    default:
                        raa raaVar3 = iaaVar.c.y;
                        faa faaVar3 = raaVar3.P;
                        if (faaVar3.a) {
                            faa faaVar4 = raaVar3.N;
                            if (faaVar4 != null) {
                                faaVar3.a = false;
                                faaVar4.a = false;
                            } else {
                                faaVar3.a = false;
                            }
                            raaVar3.g(true);
                            raaVar3.e();
                            raaVar3.O.a(raaVar3);
                        }
                        iaa iaaVar3 = raaVar3.f;
                        if (iaaVar3 != null) {
                            iaaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!raaVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ag6.M0(2131744960, null), false, raaVar.s);
        if (raaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final iaa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iaa iaaVar = this.b;
                switch (b) {
                    case 0:
                        raa raaVar2 = iaaVar.c.y;
                        faa faaVar = raaVar2.P;
                        if (!faaVar.a) {
                            faa faaVar2 = raaVar2.N;
                            if (faaVar2 != null) {
                                faaVar.a = true;
                                faaVar2.a = true;
                            } else {
                                faaVar.a = true;
                            }
                            raaVar2.g(true);
                            raaVar2.e();
                            raaVar2.O.a(raaVar2);
                        }
                        iaa iaaVar2 = raaVar2.f;
                        if (iaaVar2 != null) {
                            iaaVar2.a();
                            return;
                        }
                        return;
                    default:
                        raa raaVar3 = iaaVar.c.y;
                        faa faaVar3 = raaVar3.P;
                        if (faaVar3.a) {
                            faa faaVar4 = raaVar3.N;
                            if (faaVar4 != null) {
                                faaVar3.a = false;
                                faaVar4.a = false;
                            } else {
                                faaVar3.a = false;
                            }
                            raaVar3.g(true);
                            raaVar3.e();
                            raaVar3.O.a(raaVar3);
                        }
                        iaa iaaVar3 = raaVar3.f;
                        if (iaaVar3 != null) {
                            iaaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View k8Var = new k8(lvb.H8, raaVar.s, jaaVar.getContext());
        k8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var, j0f.o(-1, 8));
        if (z) {
            i4 = 2131744097;
        } else {
            i4 = 2131744040;
        }
        String M0 = ag6.M0(i4, null);
        w73 w73Var = raaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        jwb.X(textView, lvb.j5, w73Var);
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(pl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, j0f.o(-1, -2));
    }
}
