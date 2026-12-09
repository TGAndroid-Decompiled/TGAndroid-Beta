package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class oba extends h9 {
    public final pba c;

    public oba(pba pbaVar, Context context, g83 g83Var) {
        super(context, g83Var, false);
        this.c = pbaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(vo2.f(0.18f, -16777216, -1));
        pba pbaVar = this.c;
        xba xbaVar = pbaVar.y;
        wba wbaVar = xbaVar.F;
        if (wbaVar != null && wbaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (xbaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744953;
        } else {
            i2 = 2131744954;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, kh6.M0(i2, null), false, xbaVar.s);
        if (!xbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final oba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oba obaVar = this.b;
                switch (b) {
                    case 0:
                        xba xbaVar2 = obaVar.c.y;
                        lba lbaVar = xbaVar2.P;
                        if (!lbaVar.a) {
                            lba lbaVar2 = xbaVar2.N;
                            if (lbaVar2 != null) {
                                lbaVar.a = true;
                                lbaVar2.a = true;
                            } else {
                                lbaVar.a = true;
                            }
                            xbaVar2.g(true);
                            xbaVar2.e();
                            xbaVar2.O.a(xbaVar2);
                        }
                        oba obaVar2 = xbaVar2.f;
                        if (obaVar2 != null) {
                            obaVar2.a();
                            return;
                        }
                        return;
                    default:
                        xba xbaVar3 = obaVar.c.y;
                        lba lbaVar3 = xbaVar3.P;
                        if (lbaVar3.a) {
                            lba lbaVar4 = xbaVar3.N;
                            if (lbaVar4 != null) {
                                lbaVar3.a = false;
                                lbaVar4.a = false;
                            } else {
                                lbaVar3.a = false;
                            }
                            xbaVar3.g(true);
                            xbaVar3.e();
                            xbaVar3.O.a(xbaVar3);
                        }
                        oba obaVar3 = xbaVar3.f;
                        if (obaVar3 != null) {
                            obaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!xbaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, kh6.M0(2131744952, null), false, xbaVar.s);
        if (xbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final oba b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oba obaVar = this.b;
                switch (b) {
                    case 0:
                        xba xbaVar2 = obaVar.c.y;
                        lba lbaVar = xbaVar2.P;
                        if (!lbaVar.a) {
                            lba lbaVar2 = xbaVar2.N;
                            if (lbaVar2 != null) {
                                lbaVar.a = true;
                                lbaVar2.a = true;
                            } else {
                                lbaVar.a = true;
                            }
                            xbaVar2.g(true);
                            xbaVar2.e();
                            xbaVar2.O.a(xbaVar2);
                        }
                        oba obaVar2 = xbaVar2.f;
                        if (obaVar2 != null) {
                            obaVar2.a();
                            return;
                        }
                        return;
                    default:
                        xba xbaVar3 = obaVar.c.y;
                        lba lbaVar3 = xbaVar3.P;
                        if (lbaVar3.a) {
                            lba lbaVar4 = xbaVar3.N;
                            if (lbaVar4 != null) {
                                lbaVar3.a = false;
                                lbaVar4.a = false;
                            } else {
                                lbaVar3.a = false;
                            }
                            xbaVar3.g(true);
                            xbaVar3.e();
                            xbaVar3.O.a(xbaVar3);
                        }
                        oba obaVar3 = xbaVar3.f;
                        if (obaVar3 != null) {
                            obaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(nwb.H8, xbaVar.s, pbaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, k1f.o(-1, 8));
        if (z) {
            i4 = 2131744089;
        } else {
            i4 = 2131744032;
        }
        String M0 = kh6.M0(i4, null);
        g83 g83Var = xbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        lxb.X(textView, nwb.j5, g83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, k1f.o(-1, -2));
    }
}
