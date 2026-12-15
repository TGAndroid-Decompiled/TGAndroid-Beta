package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class d2a extends oa {
    public final SaveToGallerySettingsActivity d;

    public d2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        return ((e2a) this.d.s.get(i)).a;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String str;
        View view = fh9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((e2a) arrayList.get(i)).a == 1) {
            yub yubVar = (yub) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            yubVar.setNeedDivider(z);
        } else if (((e2a) arrayList.get(i)).a == 6) {
            cvb cvbVar = (cvb) view;
            h2a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                cvbVar.f(ii6.M0(2131745560, null), d0.a, true);
                int i2 = eyb.Uj;
                cvbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232148);
                saveToGallerySettingsActivity.c0(cvbVar, i2);
                return;
            }
            cvbVar.f(ii6.M0(2131745553, null), d0.b, false);
            int i3 = eyb.Rj;
            cvbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232151);
            saveToGallerySettingsActivity.c0(cvbVar, i3);
        } else if (((e2a) arrayList.get(i)).a == 7) {
            ovb ovbVar = (ovb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.d0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    ovbVar.setText(ii6.a0("SaveToGalleryVideoHintCurrent", null, 2131745556, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    ovbVar.setText(ii6.a0("SaveToGalleryVideoHintUser", null, 2131745554, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    ovbVar.setText(ii6.a0("SaveToGalleryVideoHintChannels", null, 2131745557, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    ovbVar.setText(ii6.a0("SaveToGalleryVideoHintGroup", null, 2131745555, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            ovbVar.setText(((e2a) arrayList.get(i)).d);
        } else if (((e2a) arrayList.get(i)).a == 5) {
            ((wl5) view).setText(((e2a) arrayList.get(i)).d);
        } else if (((e2a) arrayList.get(i)).a == 2) {
            clc clcVar = (clc) view;
            g2a g2aVar = ((e2a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(g2aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = ii6.M0(2131745541, null);
                } else {
                    str = by2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            clcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (g2aVar.a()) {
                if (g2aVar.a) {
                    sb.append(ii6.M0(2131745560, null));
                }
                if (g2aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = g2aVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(ii6.a0("SaveToGalleryVideosUpTo", null, 2131745552, bm.j0(j2, true, false)));
                    } else {
                        sb.append(ii6.a0("SaveToGalleryVideos", null, 2131745553, new Object[0]));
                    }
                }
            } else {
                sb.append(ii6.M0(2131745561, null));
            }
            if (i == arrayList.size() - 1 || ((e2a) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            clcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        blc blcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                yub yubVar = new yub(viewGroup.getContext());
                yubVar.o(2131232109, ii6.M0(2131747565, null), true);
                yubVar.g(eyb.p6, eyb.o6);
                gzb.h(eyb.X5, null, yubVar);
                view = yubVar;
                break;
            case 2:
                View clcVar = new clc(4, 0, null, viewGroup.getContext(), false, false);
                gzb.h(eyb.X5, null, clcVar);
                linearLayout = clcVar;
                view = linearLayout;
                break;
            case 3:
                blcVar = new ama(viewGroup.getContext(), (qs9) null);
                view = blcVar;
                break;
            case 4:
                yub yubVar2 = new yub(viewGroup.getContext());
                yubVar2.k(ii6.M0(2131747557, null), false);
                yubVar2.g(-1, eyb.j7);
                gzb.h(eyb.X5, null, yubVar2);
                blcVar = yubVar2;
                view = blcVar;
                break;
            case 5:
                View wl5Var = new wl5(viewGroup.getContext());
                gzb.h(eyb.X5, null, wl5Var);
                blcVar = wl5Var;
                view = blcVar;
                break;
            case 6:
                View cvbVar = new cvb(viewGroup.getContext());
                gzb.h(eyb.X5, null, cvbVar);
                blcVar = cvbVar;
                view = blcVar;
                break;
            case 7:
                view = new ovb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                t7a t7aVar = new t7a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                f2a f2aVar = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar.setTextSize(bm.M(13.0f));
                f2aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(f2aVar, j3f.e(-2, -2, 83));
                f2a f2aVar2 = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(f2aVar2, j3f.e(-2, -2, 81));
                f2a f2aVar3 = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar3.setTextSize(bm.M(13.0f));
                f2aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(f2aVar3, j3f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, j3f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(t7aVar, j3f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                t7aVar.setReportChanges(true);
                t7aVar.setDelegate(new mo2(this, t7aVar, f2aVar, f2aVar2, f2aVar3));
                if (((float) j) > 7.340032E7f) {
                    f = o40.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                t7aVar.setProgress(f);
                t7aVar.y.k(false, t7aVar.getProgress());
                gzb.h(eyb.X5, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                blc blcVar2 = new blc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (si3.D(saveToGallerySettingsActivity.b)) {
                    M0 = mj7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = mj7.s1(SaveToGallerySettingsActivity.b0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                blcVar2.a(null, M0);
                gzb.h(eyb.X5, saveToGallerySettingsActivity.getResourceProvider(), blcVar2);
                blcVar = blcVar2;
                view = blcVar;
                break;
            case 10:
                blcVar = new ama(viewGroup.getContext(), (qs9) null);
                view = blcVar;
                break;
        }
        return e37.h(view, view, -1, -2);
    }
}
