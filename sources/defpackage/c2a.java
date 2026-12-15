package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class c2a extends oa {
    public final SaveToGallerySettingsActivity d;

    public c2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        return ((d2a) this.d.s.get(i)).a;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String str;
        View view = eh9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((d2a) arrayList.get(i)).a == 1) {
            wub wubVar = (wub) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            wubVar.setNeedDivider(z);
        } else if (((d2a) arrayList.get(i)).a == 6) {
            avb avbVar = (avb) view;
            g2a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                avbVar.f(hi6.M0(2131745560, null), d0.a, true);
                int i2 = cyb.Uj;
                avbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232148);
                saveToGallerySettingsActivity.c0(avbVar, i2);
                return;
            }
            avbVar.f(hi6.M0(2131745553, null), d0.b, false);
            int i3 = cyb.Rj;
            avbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232151);
            saveToGallerySettingsActivity.c0(avbVar, i3);
        } else if (((d2a) arrayList.get(i)).a == 7) {
            mvb mvbVar = (mvb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.d0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    mvbVar.setText(hi6.a0("SaveToGalleryVideoHintCurrent", null, 2131745556, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    mvbVar.setText(hi6.a0("SaveToGalleryVideoHintUser", null, 2131745554, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    mvbVar.setText(hi6.a0("SaveToGalleryVideoHintChannels", null, 2131745557, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    mvbVar.setText(hi6.a0("SaveToGalleryVideoHintGroup", null, 2131745555, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            mvbVar.setText(((d2a) arrayList.get(i)).d);
        } else if (((d2a) arrayList.get(i)).a == 5) {
            ((vl5) view).setText(((d2a) arrayList.get(i)).d);
        } else if (((d2a) arrayList.get(i)).a == 2) {
            alc alcVar = (alc) view;
            f2a f2aVar = ((d2a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(f2aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = hi6.M0(2131745541, null);
                } else {
                    str = by2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            alcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (f2aVar.a()) {
                if (f2aVar.a) {
                    sb.append(hi6.M0(2131745560, null));
                }
                if (f2aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = f2aVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(hi6.a0("SaveToGalleryVideosUpTo", null, 2131745552, bm.j0(j2, true, false)));
                    } else {
                        sb.append(hi6.a0("SaveToGalleryVideos", null, 2131745553, new Object[0]));
                    }
                }
            } else {
                sb.append(hi6.M0(2131745561, null));
            }
            if (i == arrayList.size() - 1 || ((d2a) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            alcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        zkc zkcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                wub wubVar = new wub(viewGroup.getContext());
                wubVar.o(2131232109, hi6.M0(2131747565, null), true);
                wubVar.g(cyb.p6, cyb.o6);
                ezb.h(cyb.X5, null, wubVar);
                view = wubVar;
                break;
            case 2:
                View alcVar = new alc(4, 0, null, viewGroup.getContext(), false, false);
                ezb.h(cyb.X5, null, alcVar);
                linearLayout = alcVar;
                view = linearLayout;
                break;
            case 3:
                zkcVar = new zla(viewGroup.getContext(), (ps9) null);
                view = zkcVar;
                break;
            case 4:
                wub wubVar2 = new wub(viewGroup.getContext());
                wubVar2.k(hi6.M0(2131747557, null), false);
                wubVar2.g(-1, cyb.j7);
                ezb.h(cyb.X5, null, wubVar2);
                zkcVar = wubVar2;
                view = zkcVar;
                break;
            case 5:
                View vl5Var = new vl5(viewGroup.getContext());
                ezb.h(cyb.X5, null, vl5Var);
                zkcVar = vl5Var;
                view = zkcVar;
                break;
            case 6:
                View avbVar = new avb(viewGroup.getContext());
                ezb.h(cyb.X5, null, avbVar);
                zkcVar = avbVar;
                view = zkcVar;
                break;
            case 7:
                view = new mvb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                s7a s7aVar = new s7a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                e2a e2aVar = new e2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e2aVar.setTextSize(bm.M(13.0f));
                e2aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(e2aVar, h3f.e(-2, -2, 83));
                e2a e2aVar2 = new e2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e2aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(e2aVar2, h3f.e(-2, -2, 81));
                e2a e2aVar3 = new e2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                e2aVar3.setTextSize(bm.M(13.0f));
                e2aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(e2aVar3, h3f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, h3f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(s7aVar, h3f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                s7aVar.setReportChanges(true);
                s7aVar.setDelegate(new mo2(this, s7aVar, e2aVar, e2aVar2, e2aVar3));
                if (((float) j) > 7.340032E7f) {
                    f = o40.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                s7aVar.setProgress(f);
                s7aVar.y.k(false, s7aVar.getProgress());
                ezb.h(cyb.X5, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                zkc zkcVar2 = new zkc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (si3.D(saveToGallerySettingsActivity.b)) {
                    M0 = lj7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = lj7.s1(SaveToGallerySettingsActivity.b0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                zkcVar2.a(null, M0);
                ezb.h(cyb.X5, saveToGallerySettingsActivity.getResourceProvider(), zkcVar2);
                zkcVar = zkcVar2;
                view = zkcVar;
                break;
            case 10:
                zkcVar = new zla(viewGroup.getContext(), (ps9) null);
                view = zkcVar;
                break;
        }
        return d37.h(view, view, -1, -2);
    }
}
