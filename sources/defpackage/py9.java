package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class py9 extends la {
    public final SaveToGallerySettingsActivity d;

    public py9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 1 || i == 2 || i == 4 || i == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.s.size();
    }

    @Override
    public final int d(int i) {
        return ((qy9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        View view = pd9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((qy9) arrayList.get(i)).a == 1) {
            qqb qqbVar = (qqb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            qqbVar.setNeedDivider(z);
        } else if (((qy9) arrayList.get(i)).a == 6) {
            uqb uqbVar = (uqb) view;
            ty9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                uqbVar.f(qf6.M0(2131745633, null), c0.a, true);
                int i2 = wtb.ck;
                uqbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.b0(uqbVar, i2);
                return;
            }
            uqbVar.f(qf6.M0(2131745626, null), c0.b, false);
            int i3 = wtb.Zj;
            uqbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.b0(uqbVar, i3);
        } else if (((qy9) arrayList.get(i)).a == 7) {
            grb grbVar = (grb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    grbVar.setText(qf6.a0("SaveToGalleryVideoHintCurrent", null, 2131745629, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    grbVar.setText(qf6.a0("SaveToGalleryVideoHintUser", null, 2131745627, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    grbVar.setText(qf6.a0("SaveToGalleryVideoHintChannels", null, 2131745630, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    grbVar.setText(qf6.a0("SaveToGalleryVideoHintGroup", null, 2131745628, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            grbVar.setText(((qy9) arrayList.get(i)).d);
        } else if (((qy9) arrayList.get(i)).a == 5) {
            ((hj5) view).setText(((qy9) arrayList.get(i)).d);
        } else if (((qy9) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) view;
            sy9 sy9Var = ((qy9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(sy9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = qf6.M0(2131745614, null);
                } else {
                    str = jx2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            vgcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (sy9Var.a()) {
                if (sy9Var.a) {
                    sb.append(qf6.M0(2131745633, null));
                }
                if (sy9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = sy9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(qf6.a0("SaveToGalleryVideosUpTo", null, 2131745625, pl.j0(j2, true, false)));
                    } else {
                        sb.append(qf6.a0("SaveToGalleryVideos", null, 2131745626, new Object[0]));
                    }
                }
            } else {
                sb.append(qf6.M0(2131745634, null));
            }
            if (i == arrayList.size() - 1 || ((qy9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vgcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        int i2;
        TLObject M0;
        int i3;
        ugc ugcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                qqb qqbVar = new qqb(viewGroup.getContext());
                qqbVar.o(2131232107, qf6.M0(2131747637, null), true);
                qqbVar.g(wtb.v6, wtb.u6);
                uub.h(wtb.d6, null, qqbVar);
                view = qqbVar;
                break;
            case 2:
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                uub.h(wtb.d6, null, vgcVar);
                linearLayout = vgcVar;
                view = linearLayout;
                break;
            case 3:
                ugcVar = new fia(viewGroup.getContext(), (ep9) null);
                view = ugcVar;
                break;
            case 4:
                qqb qqbVar2 = new qqb(viewGroup.getContext());
                qqbVar2.k(qf6.M0(2131747629, null), false);
                qqbVar2.g(-1, wtb.p7);
                uub.h(wtb.d6, null, qqbVar2);
                ugcVar = qqbVar2;
                view = ugcVar;
                break;
            case 5:
                View hj5Var = new hj5(viewGroup.getContext());
                uub.h(wtb.d6, null, hj5Var);
                ugcVar = hj5Var;
                view = ugcVar;
                break;
            case 6:
                View uqbVar = new uqb(viewGroup.getContext());
                uub.h(wtb.d6, null, uqbVar);
                ugcVar = uqbVar;
                view = ugcVar;
                break;
            case 7:
                view = new grb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                f4a f4aVar = new f4a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                ry9 ry9Var = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var.setTextSize(pl.M(13.0f));
                ry9Var.setText(pl.j0(524288L, true, false));
                frameLayout.addView(ry9Var, sye.e(-2, -2, 83));
                ry9 ry9Var2 = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var2.setTextSize(pl.M(13.0f));
                frameLayout.addView(ry9Var2, sye.e(-2, -2, 81));
                ry9 ry9Var3 = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var3.setTextSize(pl.M(13.0f));
                ry9Var3.setText(pl.j0(4194304000L, true, false));
                frameLayout.addView(ry9Var3, sye.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, sye.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(f4aVar, sye.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                f4aVar.setReportChanges(true);
                f4aVar.setDelegate(new sn2(this, f4aVar, ry9Var, ry9Var2, ry9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = a10.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                f4aVar.setProgress(f);
                f4aVar.y.n(false, f4aVar.getProgress());
                uub.h(wtb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                ugc ugcVar2 = new ugc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (vh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ah7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ah7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                ugcVar2.a(null, M0);
                uub.h(wtb.d6, saveToGallerySettingsActivity.getResourceProvider(), ugcVar2);
                ugcVar = ugcVar2;
                view = ugcVar;
                break;
            case 10:
                ugcVar = new fia(viewGroup.getContext(), (ep9) null);
                view = ugcVar;
                break;
        }
        return x07.h(view, view, -1, -2);
    }
}
