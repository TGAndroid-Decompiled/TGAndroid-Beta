package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class cqb implements hwb {
    public final uo9 a;
    public final u89 b;
    public final int[] c;
    public final boolean d;
    public bqb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public cqb(uo9 uo9Var, boolean z) {
        this.c = new int[2];
        this.a = uo9Var;
        this.d = z;
        this.b = null;
    }

    public static cqb a(uo9 uo9Var) {
        return new cqb(uo9Var, false);
    }

    @Override
    public final void a0(long j, int i, tm8 tm8Var) {
        ArrayList arrayList;
        int i2 = 0;
        uo9 uo9Var = this.a;
        if (uo9Var != null) {
            if (uo9Var.getParent() instanceof en3) {
                en3 en3Var = (en3) uo9Var.getParent();
                if (en3Var.k(j)) {
                    en3Var.f0.add(tm8Var);
                    return;
                } else {
                    tm8Var.run();
                    return;
                }
            } else if (uo9Var.getParent() instanceof mma) {
                mma mmaVar = (mma) uo9Var.getParent();
                mm4 mm4Var = mmaVar.y;
                ima imaVar = mmaVar.x;
                if (imaVar != null && (arrayList = imaVar.c) != null && mm4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            fma fmaVar = (fma) arrayList.get(i2);
                            if (fmaVar != null) {
                                TL_stories.StoryReaction storyReaction = fmaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && km3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = mm4Var.K0();
                        int M0 = mm4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            mm4Var.g1(i2, cn.M(60.0f));
                            uo9Var.post(tm8Var);
                            return;
                        }
                    }
                }
                tm8Var.run();
                return;
            }
        }
        if (this.d) {
            upb R1 = pq7.v1(hwc.w0).R1();
            ArrayList arrayList2 = R1.h;
            R1.u(arrayList2);
            Collections.sort(arrayList2, R1.J);
            j38.f(R1.a).k(j38.E5, new Object[0]);
        }
        tm8Var.run();
    }

    public final void b(iwb iwbVar) {
        View view = iwbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof aqb) {
            int[] iArr = this.c;
            ((aqb) view).b(iArr);
            iwbVar.h = iArr[0];
            iwbVar.i = iArr[1] - this.s;
        } else if (view instanceof so0) {
            iwbVar.h = ((so0) view).i3;
            iwbVar.i = (view.getMeasuredHeight() - iwbVar.g.getPaddingBottom()) - this.s;
        } else {
            iwbVar.h = view.getPaddingTop();
            iwbVar.i = (iwbVar.g.getMeasuredHeight() - iwbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void h(boolean z) {
        bqb bqbVar = this.e;
        if (bqbVar != null) {
            bqbVar.h(z);
        }
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        en3 en3Var;
        ViewGroup viewGroup;
        boolean z;
        fwb fwbVar = null;
        iwbVar.a = null;
        iwbVar.b = null;
        iwbVar.c = null;
        iwbVar.e = null;
        uo9 uo9Var = this.a;
        if (uo9Var != null && (uo9Var.getParent() instanceof en3)) {
            en3Var = (en3) uo9Var.getParent();
        } else {
            en3Var = null;
        }
        if (en3Var != null && !en3Var.g()) {
            viewGroup = en3Var.r;
        } else {
            viewGroup = uo9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof dn3) {
                    dn3 dn3Var = (dn3) childAt;
                    if (dn3Var.I == j) {
                        iwbVar.a = childAt;
                        iwbVar.b = dn3Var.r;
                        iwbVar.m = dn3Var.S;
                        iwbVar.d = dn3Var.V;
                        en3 en3Var2 = (en3) dn3Var.getParent().getParent();
                        iwbVar.g = en3Var2;
                        iwbVar.i = 0.0f;
                        iwbVar.h = 0.0f;
                        iwbVar.k = 1.0f;
                        if (dn3Var.K && en3Var2.g()) {
                            iwbVar.f = new wka(new Path(), (byte) 24);
                            return true;
                        }
                        iwbVar.f = fwbVar;
                        return true;
                    }
                } else if (childAt instanceof cm3) {
                    cm3 cm3Var = (cm3) childAt;
                    ImageReceiver imageReceiver = cm3Var.b2;
                    ul3 ul3Var = cm3Var.x0;
                    int i5 = (cm3Var.getDialogId() > j ? 1 : (cm3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && cm3Var.R())) {
                        iwbVar.a = childAt;
                        iwbVar.m = ul3Var;
                        iwbVar.b = imageReceiver;
                        iwbVar.g = (View) cm3Var.getParent();
                        if (z2) {
                            iwbVar.l = imageReceiver;
                            boolean z3 = ul3Var.w;
                        }
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    if (eg2Var.getMessageObject().i1() == i) {
                        iwbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            iwbVar.c = eg2Var.b8;
                        } else {
                            iwbVar.c = eg2Var.getPhotoImage();
                        }
                        iwbVar.g = (View) eg2Var.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof fo1) {
                    fo1 fo1Var = (fo1) childAt;
                    if (fo1Var.getMessageObject().i1() == i) {
                        iwbVar.a = childAt;
                        if (fo1Var.getMessageObject().k.media.storyItem.noforwards) {
                            iwbVar.b = fo1Var.getPhotoImage();
                        } else {
                            iwbVar.c = fo1Var.getPhotoImage();
                        }
                        iwbVar.g = (View) fo1Var.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if ((childAt instanceof d2b) && uo9Var != null) {
                    d2b d2bVar = (d2b) childAt;
                    fi7 messageObject = d2bVar.getMessageObject();
                    if ((d2bVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.I4() && messageObject.i1() == i2 && messageObject.l.dialogId == j)) {
                        bo9 fastScroll = uo9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        iwbVar.a = childAt;
                        iwbVar.c = d2bVar.c;
                        iwbVar.e = new kl8(d2bVar, fastScroll, iArr, (byte) 15);
                        iwbVar.g = (View) d2bVar.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof ewc) {
                    ewc ewcVar = (ewc) childAt;
                    if (ewcVar.getDialogId() == j) {
                        ge0 ge0Var = ewcVar.a;
                        iwbVar.a = ge0Var;
                        iwbVar.m = ewcVar.a0;
                        iwbVar.b = ge0Var.getImageReceiver();
                        iwbVar.g = (View) ewcVar.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof zk9) {
                    zk9 zk9Var = (zk9) childAt;
                    yg0 yg0Var = zk9Var.h;
                    if (zk9Var.H != j) {
                        continue;
                    } else {
                        if (yg0Var != null && yg0Var.getImageReceiver() != null && yg0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zk9Var.n == i2 && z) {
                            iwbVar.a = yg0Var;
                            iwbVar.c = yg0Var.getImageReceiver();
                            iwbVar.g = (View) zk9Var.getParent();
                            float alphaInternal = zk9Var.getAlphaInternal() * zk9Var.getAlpha();
                            iwbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                iwbVar.j = paint;
                                paint.setColor(l8c.u0(l8c.b5, zk9Var.getResourcesProvider()));
                            }
                            b(iwbVar);
                            return true;
                        } else if (!z) {
                            yk9 yk9Var = zk9Var.c;
                            iwbVar.a = yk9Var;
                            iwbVar.m = zk9Var.I;
                            iwbVar.b = yk9Var.getImageReceiver();
                            iwbVar.g = (View) zk9Var.getParent();
                            float alphaInternal2 = zk9Var.getAlphaInternal() * zk9Var.getAlpha();
                            iwbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                iwbVar.j = paint2;
                                paint2.setColor(l8c.u0(l8c.b5, zk9Var.getResourcesProvider()));
                            }
                            b(iwbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof tc9) {
                    tc9 tc9Var = (tc9) childAt;
                    if (tc9Var.getDialogId() == j) {
                        iwbVar.a = tc9Var;
                        iwbVar.m = tc9Var.y0;
                        iwbVar.b = tc9Var.n;
                        iwbVar.g = (View) tc9Var.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof olb) {
                    olb olbVar = (olb) childAt;
                    if (olbVar.getPostInfo().b() == i2) {
                        iwbVar.a = olbVar.getImageView();
                        iwbVar.m = olbVar.getStoryAvatarParams();
                        iwbVar.c = olbVar.getImageView().getImageReceiver();
                        iwbVar.g = (View) olbVar.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else if (childAt instanceof yw6) {
                    yw6 yw6Var = (yw6) childAt;
                    if (yw6Var.getStoryItem() != null && yw6Var.getStoryItem().dialogId == j && yw6Var.getStoryItem().messageId == i) {
                        iwbVar.a = yw6Var.getAvatarImageView();
                        iwbVar.m = yw6Var.getStoryAvatarParams();
                        iwbVar.b = yw6Var.getAvatarImageView().getImageReceiver();
                        iwbVar.g = (View) yw6Var.getParent();
                        iwbVar.k = 1.0f;
                        b(iwbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                fwbVar = null;
            }
        }
        return false;
    }

    public cqb(u89 u89Var) {
        this.c = new int[2];
        this.b = u89Var;
        this.a = null;
    }
}
