package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class hba extends h9 {
    public final iba c;

    public hba(iba ibaVar, Context context, e83 e83Var) {
        super(context, e83Var, false);
        this.c = ibaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(vo2.f(0.18f, -16777216, -1));
        iba ibaVar = this.c;
        qba qbaVar = ibaVar.y;
        pba pbaVar = qbaVar.F;
        if (pbaVar != null && pbaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (qbaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744939;
        } else {
            i2 = 2131744940;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, jh6.M0(i2, null), false, qbaVar.s);
        if (!qbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final hba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hba hbaVar = this.b;
                switch (b) {
                    case 0:
                        qba qbaVar2 = hbaVar.c.y;
                        eba ebaVar = qbaVar2.P;
                        if (!ebaVar.a) {
                            eba ebaVar2 = qbaVar2.N;
                            if (ebaVar2 != null) {
                                ebaVar.a = true;
                                ebaVar2.a = true;
                            } else {
                                ebaVar.a = true;
                            }
                            qbaVar2.g(true);
                            qbaVar2.e();
                            qbaVar2.O.a(qbaVar2);
                        }
                        hba hbaVar2 = qbaVar2.f;
                        if (hbaVar2 != null) {
                            hbaVar2.a();
                            return;
                        }
                        return;
                    default:
                        qba qbaVar3 = hbaVar.c.y;
                        eba ebaVar3 = qbaVar3.P;
                        if (ebaVar3.a) {
                            eba ebaVar4 = qbaVar3.N;
                            if (ebaVar4 != null) {
                                ebaVar3.a = false;
                                ebaVar4.a = false;
                            } else {
                                ebaVar3.a = false;
                            }
                            qbaVar3.g(true);
                            qbaVar3.e();
                            qbaVar3.O.a(qbaVar3);
                        }
                        hba hbaVar3 = qbaVar3.f;
                        if (hbaVar3 != null) {
                            hbaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!qbaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, jh6.M0(2131744938, null), false, qbaVar.s);
        if (qbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final hba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hba hbaVar = this.b;
                switch (b) {
                    case 0:
                        qba qbaVar2 = hbaVar.c.y;
                        eba ebaVar = qbaVar2.P;
                        if (!ebaVar.a) {
                            eba ebaVar2 = qbaVar2.N;
                            if (ebaVar2 != null) {
                                ebaVar.a = true;
                                ebaVar2.a = true;
                            } else {
                                ebaVar.a = true;
                            }
                            qbaVar2.g(true);
                            qbaVar2.e();
                            qbaVar2.O.a(qbaVar2);
                        }
                        hba hbaVar2 = qbaVar2.f;
                        if (hbaVar2 != null) {
                            hbaVar2.a();
                            return;
                        }
                        return;
                    default:
                        qba qbaVar3 = hbaVar.c.y;
                        eba ebaVar3 = qbaVar3.P;
                        if (ebaVar3.a) {
                            eba ebaVar4 = qbaVar3.N;
                            if (ebaVar4 != null) {
                                ebaVar3.a = false;
                                ebaVar4.a = false;
                            } else {
                                ebaVar3.a = false;
                            }
                            qbaVar3.g(true);
                            qbaVar3.e();
                            qbaVar3.O.a(qbaVar3);
                        }
                        hba hbaVar3 = qbaVar3.f;
                        if (hbaVar3 != null) {
                            hbaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(jwb.H8, qbaVar.s, ibaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, b1f.o(-1, 8));
        if (z) {
            i4 = 2131744075;
        } else {
            i4 = 2131744018;
        }
        String M0 = jh6.M0(i4, null);
        e83 e83Var = qbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        hxb.X(textView, jwb.j5, e83Var);
        textView.setPadding(am.M(13.0f), am.M(8.0f), am.M(13.0f), am.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(am.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, b1f.o(-1, -2));
    }
}
