package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qza implements lo9 {
    public final hza a;
    public final a2b b;

    public qza(a2b a2bVar, hza hzaVar) {
        this.b = a2bVar;
        this.a = hzaVar;
    }

    @Override
    public final void e() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override
    public final boolean mo4f(float f, float f2, int i, View view) {
        int i2;
        View view2 = view;
        a2b a2bVar = this.b;
        o0b o0bVar = a2bVar.Q;
        int i3 = 0;
        if (a2bVar.s0()) {
            return false;
        }
        hza hzaVar = this.a;
        if (hzaVar.h.getAdapter() == a2bVar.L) {
            return false;
        }
        if (a2bVar.r1 && hzaVar.y != 11) {
            kza kzaVar = hzaVar.h;
            io9 io9Var = kzaVar.X0;
            if (io9Var != null) {
                io9Var.d(i, view2);
                return true;
            }
            jo9 jo9Var = kzaVar.Y0;
            if (jo9Var != null) {
                jo9Var.f(0.0f, 0.0f, i, view2);
                return true;
            }
        } else {
            int i4 = hzaVar.y;
            if (i4 == 7 && (view2 instanceof ewc)) {
                if (!o0bVar.e.isEmpty()) {
                    if (i >= o0bVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) o0bVar.e.get(i)).intValue();
                } else {
                    i2 = i;
                }
                if (i2 < 0 || i2 >= o0bVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = o0bVar.d.participants.participants.get(i2);
                uo9 uo9Var = (uo9) view2.getParent();
                while (true) {
                    if (i3 >= uo9Var.getChildCount()) {
                        break;
                    }
                    View childAt = uo9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return a2bVar.U0(chatParticipant, true, view2);
            } else if (i4 == 1 && (view2 instanceof aya)) {
                return a2bVar.T0(((aya) view2).getMessage(), view2, 0, true);
            } else {
                if (i4 == 3 && (view2 instanceof dya)) {
                    return a2bVar.T0(((dya) view2).getMessage(), view2, 0, true);
                }
                if ((i4 == 2 || i4 == 4) && (view2 instanceof wxa)) {
                    return a2bVar.T0(((wxa) view2).getMessage(), view2, 0, true);
                }
                if (i4 == 5 && (view2 instanceof t13)) {
                    return a2bVar.T0((fi7) ((t13) view2).getParentObject(), view2, 0, true);
                }
                if ((i4 == 0 || (a2b.m0(i4) && a2bVar.p())) && (view2 instanceof d2b)) {
                    fi7 messageObject = ((d2b) view2).getMessageObject();
                    if (messageObject == null) {
                        return false;
                    }
                    return a2bVar.T0(messageObject, view2, hzaVar.y, true);
                }
                int i5 = hzaVar.y;
                if (i5 == 10) {
                    n0b n0bVar = a2bVar.J;
                    ArrayList arrayList = n0bVar.d;
                    a2b a2bVar2 = n0bVar.f;
                    if (i >= 0 && i < arrayList.size()) {
                        TLObject tLObject = (TLObject) arrayList.get(i);
                        Bundle bundle = new Bundle();
                        boolean z = tLObject instanceof TLRPC.Chat;
                        if (z) {
                            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                        } else if (tLObject instanceof TLRPC.User) {
                            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                        }
                        yx1 yx1Var = new yx1(bundle);
                        e eVar = a2bVar2.k1;
                        h8c h8cVar = a2bVar2.u1;
                        if (eVar instanceof ProfileActivity) {
                            ProfileActivity profileActivity = (ProfileActivity) eVar;
                            if (profileActivity.X != null) {
                                int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                                int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.scale(0.16666667f, 0.16666667f);
                                profileActivity.fragmentView.draw(canvas);
                                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
                                profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                                profileActivity.X.setAlpha(0.0f);
                                profileActivity.X.setVisibility(0);
                            }
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 2, h8cVar, a2bVar2.getContext());
                        n9c.h(l8c.A8, h8cVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z) {
                            c8 c8Var = new c8(a2bVar2.getContext(), false, false);
                            c8Var.k(xo6.M0(2131747373, null), 2131232103, null);
                            c8Var.setMinimumWidth(160);
                            c8Var.setOnClickListener(new rxa(n0bVar, (byte) 1));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                            c8 c8Var2 = new c8(a2bVar2.getContext(), false, false);
                            c8Var2.k(xo6.M0(2131746223, null), 2131232059, null);
                            c8Var2.setMinimumWidth(160);
                            c8Var2.setOnClickListener(new wf(n0bVar, (TLRPC.Chat) tLObject, i, (byte) 16));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                            eVar.presentFragmentAsPreviewWithMenu(yx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                            return true;
                        } else if (!(tLObject instanceof TLRPC.User)) {
                            return true;
                        } else {
                            eVar.presentFragmentAsPreview(yx1Var);
                            return true;
                        }
                    }
                } else if (i5 == 11) {
                    a2bVar.K.E(view2);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final void j(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = cn.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
