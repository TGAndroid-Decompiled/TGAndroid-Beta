package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lca extends i9 {
    public final mca c;

    public lca(mca mcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = mcaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        mca mcaVar = this.c;
        uca ucaVar = mcaVar.y;
        tca tcaVar = ucaVar.F;
        if (tcaVar != null && tcaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (ucaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744923;
        } else {
            i2 = 2131744924;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, fi6.M0(i2, null), false, ucaVar.s);
        if (!ucaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final lca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lca lcaVar = this.b;
                switch (b) {
                    case 0:
                        uca ucaVar2 = lcaVar.c.y;
                        ica icaVar = ucaVar2.P;
                        if (!icaVar.a) {
                            ica icaVar2 = ucaVar2.N;
                            if (icaVar2 != null) {
                                icaVar.a = true;
                                icaVar2.a = true;
                            } else {
                                icaVar.a = true;
                            }
                            ucaVar2.g(true);
                            ucaVar2.e();
                            ucaVar2.O.a(ucaVar2);
                        }
                        lca lcaVar2 = ucaVar2.f;
                        if (lcaVar2 != null) {
                            lcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        uca ucaVar3 = lcaVar.c.y;
                        ica icaVar3 = ucaVar3.P;
                        if (icaVar3.a) {
                            ica icaVar4 = ucaVar3.N;
                            if (icaVar4 != null) {
                                icaVar3.a = false;
                                icaVar4.a = false;
                            } else {
                                icaVar3.a = false;
                            }
                            ucaVar3.g(true);
                            ucaVar3.e();
                            ucaVar3.O.a(ucaVar3);
                        }
                        lca lcaVar3 = ucaVar3.f;
                        if (lcaVar3 != null) {
                            lcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!ucaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, fi6.M0(2131744922, null), false, ucaVar.s);
        if (ucaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final lca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lca lcaVar = this.b;
                switch (b) {
                    case 0:
                        uca ucaVar2 = lcaVar.c.y;
                        ica icaVar = ucaVar2.P;
                        if (!icaVar.a) {
                            ica icaVar2 = ucaVar2.N;
                            if (icaVar2 != null) {
                                icaVar.a = true;
                                icaVar2.a = true;
                            } else {
                                icaVar.a = true;
                            }
                            ucaVar2.g(true);
                            ucaVar2.e();
                            ucaVar2.O.a(ucaVar2);
                        }
                        lca lcaVar2 = ucaVar2.f;
                        if (lcaVar2 != null) {
                            lcaVar2.a();
                            return;
                        }
                        return;
                    default:
                        uca ucaVar3 = lcaVar.c.y;
                        ica icaVar3 = ucaVar3.P;
                        if (icaVar3.a) {
                            ica icaVar4 = ucaVar3.N;
                            if (icaVar4 != null) {
                                icaVar3.a = false;
                                icaVar4.a = false;
                            } else {
                                icaVar3.a = false;
                            }
                            ucaVar3.g(true);
                            ucaVar3.e();
                            ucaVar3.O.a(ucaVar3);
                        }
                        lca lcaVar3 = ucaVar3.f;
                        if (lcaVar3 != null) {
                            lcaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(vxb.B8, ucaVar.s, mcaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, x2f.o(-1, 8));
        if (z) {
            i4 = 2131744059;
        } else {
            i4 = 2131744002;
        }
        String M0 = fi6.M0(i4, null);
        s83 s83Var = ucaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        xyb.X(textView, vxb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, x2f.o(-1, -2));
    }
}
