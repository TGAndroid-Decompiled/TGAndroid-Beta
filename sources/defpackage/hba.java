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
public final class hba extends oa {
    public final SaveToGallerySettingsActivity d;

    public hba(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        return ((iba) this.d.s.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String str;
        View view = vp9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((iba) arrayList.get(i)).a == 1) {
            c5c c5cVar = (c5c) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            c5cVar.setNeedDivider(z);
        } else if (((iba) arrayList.get(i)).a == 6) {
            g5c g5cVar = (g5c) view;
            lba j0 = saveToGallerySettingsActivity.j0();
            if (i == saveToGallerySettingsActivity.e) {
                g5cVar.f(xo6.M0(2131745479, null), j0.a, true);
                int i2 = l8c.Uj;
                g5cVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232153);
                saveToGallerySettingsActivity.i0(g5cVar, i2);
                return;
            }
            g5cVar.f(xo6.M0(2131745472, null), j0.b, false);
            int i3 = l8c.Rj;
            g5cVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232156);
            saveToGallerySettingsActivity.i0(g5cVar, i3);
        } else if (((iba) arrayList.get(i)).a == 7) {
            s5c s5cVar = (s5c) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.j0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    s5cVar.setText(xo6.a0("SaveToGalleryVideoHintCurrent", null, 2131745475, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    s5cVar.setText(xo6.a0("SaveToGalleryVideoHintUser", null, 2131745473, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    s5cVar.setText(xo6.a0("SaveToGalleryVideoHintChannels", null, 2131745476, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    s5cVar.setText(xo6.a0("SaveToGalleryVideoHintGroup", null, 2131745474, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            s5cVar.setText(((iba) arrayList.get(i)).d);
        } else if (((iba) arrayList.get(i)).a == 5) {
            ((xr5) view).setText(((iba) arrayList.get(i)).d);
        } else if (((iba) arrayList.get(i)).a == 2) {
            ewc ewcVar = (ewc) view;
            kba kbaVar = ((iba) arrayList.get(i)).c;
            TLObject e2 = saveToGallerySettingsActivity.getMessagesController().e2(kbaVar.d);
            if (e2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) e2;
                if (user.self) {
                    str = xo6.M0(2131745460, null);
                } else {
                    str = j03.m(0, user.first_name, user.last_name);
                }
            } else if (e2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) e2).title;
            } else {
                str = null;
            }
            ewcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (kbaVar.a()) {
                if (kbaVar.a) {
                    sb.append(xo6.M0(2131745479, null));
                }
                if (kbaVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = kbaVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(xo6.a0("SaveToGalleryVideosUpTo", null, 2131745471, cn.j0(j2, true, false)));
                    } else {
                        sb.append(xo6.a0("SaveToGalleryVideos", null, 2131745472, new Object[0]));
                    }
                }
            } else {
                sb.append(xo6.M0(2131745480, null));
            }
            if (i == arrayList.size() - 1 || ((iba) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            ewcVar.d(e2, str, sb, z);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        float f;
        int i2;
        TLObject N0;
        int i3;
        dwc dwcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                c5c c5cVar = new c5c(viewGroup.getContext());
                c5cVar.o(2131232114, xo6.M0(2131747485, null), true);
                c5cVar.g(l8c.p6, l8c.o6);
                n9c.h(l8c.X5, null, c5cVar);
                view = c5cVar;
                break;
            case 2:
                View ewcVar = new ewc(4, 0, null, viewGroup.getContext(), false, false);
                n9c.h(l8c.X5, null, ewcVar);
                view = ewcVar;
                break;
            case 3:
                dwcVar = new qva(viewGroup.getContext(), (dg9) null);
                view = dwcVar;
                break;
            case 4:
                c5c c5cVar2 = new c5c(viewGroup.getContext());
                c5cVar2.k(xo6.M0(2131747477, null), false);
                c5cVar2.g(-1, l8c.j7);
                n9c.h(l8c.X5, null, c5cVar2);
                dwcVar = c5cVar2;
                view = dwcVar;
                break;
            case 5:
                View xr5Var = new xr5(viewGroup.getContext());
                n9c.h(l8c.X5, null, xr5Var);
                dwcVar = xr5Var;
                view = dwcVar;
                break;
            case 6:
                View g5cVar = new g5c(viewGroup.getContext());
                n9c.h(l8c.X5, null, g5cVar);
                dwcVar = g5cVar;
                view = dwcVar;
                break;
            case 7:
                view = new s5c(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                dha dhaVar = new dha(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                jba jbaVar = new jba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jbaVar.setTextSize(cn.M(13.0f));
                jbaVar.setText(cn.j0(524288L, true, false));
                frameLayout.addView(jbaVar, mgf.e(-2, -2, 83));
                jba jbaVar2 = new jba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jbaVar2.setTextSize(cn.M(13.0f));
                frameLayout.addView(jbaVar2, mgf.e(-2, -2, 81));
                jba jbaVar3 = new jba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                jbaVar3.setTextSize(cn.M(13.0f));
                long j = 4194304000L;
                jbaVar3.setText(cn.j0(4194304000L, true, false));
                frameLayout.addView(jbaVar3, mgf.e(-2, -2, 85));
                linearLayout.addView(frameLayout, mgf.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(dhaVar, mgf.t(-1, 38, 0, 5, 0, 5, 4));
                long j2 = saveToGallerySettingsActivity.j0().c;
                if (j2 >= 0 && j2 <= 4194304000L) {
                    j = j2;
                }
                dhaVar.setReportChanges(true);
                dhaVar.setDelegate(new rq2((byte) 14, this, dhaVar, jbaVar, jbaVar2, jbaVar3, false));
                if (((float) j) > 7.340032E7f) {
                    f = y50.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                dhaVar.setProgress(f);
                dhaVar.y.n(false, dhaVar.getProgress());
                n9c.h(l8c.X5, null, linearLayout);
                view = linearLayout;
                break;
            case 9:
                dwc dwcVar2 = new dwc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (km3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = pq7.v1(i3).a2(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = pq7.v1(i2).N0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                dwcVar2.a(null, N0);
                n9c.h(l8c.X5, saveToGallerySettingsActivity.getResourceProvider(), dwcVar2);
                dwcVar = dwcVar2;
                view = dwcVar;
                break;
            case 10:
                dwcVar = new qva(viewGroup.getContext(), (dg9) null);
                view = dwcVar;
                break;
        }
        return yz6.g(view, view, -1, -2);
    }
}
