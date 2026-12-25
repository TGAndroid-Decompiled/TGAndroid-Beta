package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class cpb implements jvb {
    public final un9 a;
    public final x79 b;
    public final int[] c;
    public final boolean d;
    public bpb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public cpb(un9 un9Var, boolean z) {
        this.c = new int[2];
        this.a = un9Var;
        this.d = z;
        this.b = null;
    }

    public static cpb a(un9 un9Var) {
        return new cpb(un9Var, false);
    }

    @Override
    public final void Z(long j, int i, tl8 tl8Var) {
        ArrayList arrayList;
        int i2 = 0;
        un9 un9Var = this.a;
        if (un9Var != null) {
            if (un9Var.getParent() instanceof cn3) {
                cn3 cn3Var = (cn3) un9Var.getParent();
                if (cn3Var.k(j)) {
                    cn3Var.f0.add(tl8Var);
                    return;
                } else {
                    tl8Var.run();
                    return;
                }
            } else if (un9Var.getParent() instanceof mla) {
                mla mlaVar = (mla) un9Var.getParent();
                km4 km4Var = mlaVar.y;
                ila ilaVar = mlaVar.x;
                if (ilaVar != null && (arrayList = ilaVar.c) != null && km4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            fla flaVar = (fla) arrayList.get(i2);
                            if (flaVar != null) {
                                TL_stories.StoryReaction storyReaction = flaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && im3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = km4Var.K0();
                        int M0 = km4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            km4Var.g1(i2, cn.M(60.0f));
                            un9Var.post(tl8Var);
                            return;
                        }
                    }
                }
                tl8Var.run();
                return;
            }
        }
        if (this.d) {
            uob S1 = cq7.w1(yuc.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            v28.f(S1.a).k(v28.E5, new Object[0]);
        }
        tl8Var.run();
    }

    public final void b(kvb kvbVar) {
        View view = kvbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof apb) {
            int[] iArr = this.c;
            ((apb) view).b(iArr);
            kvbVar.h = iArr[0];
            kvbVar.i = iArr[1] - this.s;
        } else if (view instanceof ro0) {
            kvbVar.h = ((ro0) view).i3;
            kvbVar.i = (view.getMeasuredHeight() - kvbVar.g.getPaddingBottom()) - this.s;
        } else {
            kvbVar.h = view.getPaddingTop();
            kvbVar.i = (kvbVar.g.getMeasuredHeight() - kvbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void h(boolean z) {
        bpb bpbVar = this.e;
        if (bpbVar != null) {
            bpbVar.h(z);
        }
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, kvb kvbVar) {
        cn3 cn3Var;
        ViewGroup viewGroup;
        boolean z;
        hvb hvbVar = null;
        kvbVar.a = null;
        kvbVar.b = null;
        kvbVar.c = null;
        kvbVar.e = null;
        un9 un9Var = this.a;
        if (un9Var != null && (un9Var.getParent() instanceof cn3)) {
            cn3Var = (cn3) un9Var.getParent();
        } else {
            cn3Var = null;
        }
        if (cn3Var != null && !cn3Var.g()) {
            viewGroup = cn3Var.r;
        } else {
            viewGroup = un9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof bn3) {
                    bn3 bn3Var = (bn3) childAt;
                    if (bn3Var.I == j) {
                        kvbVar.a = childAt;
                        kvbVar.b = bn3Var.r;
                        kvbVar.m = bn3Var.S;
                        kvbVar.d = bn3Var.V;
                        cn3 cn3Var2 = (cn3) bn3Var.getParent().getParent();
                        kvbVar.g = cn3Var2;
                        kvbVar.i = 0.0f;
                        kvbVar.h = 0.0f;
                        kvbVar.k = 1.0f;
                        if (bn3Var.K && cn3Var2.g()) {
                            kvbVar.f = new cka(new Path(), (byte) 23);
                            return true;
                        }
                        kvbVar.f = hvbVar;
                        return true;
                    }
                } else if (childAt instanceof am3) {
                    am3 am3Var = (am3) childAt;
                    ImageReceiver imageReceiver = am3Var.b2;
                    sl3 sl3Var = am3Var.x0;
                    int i5 = (am3Var.getDialogId() > j ? 1 : (am3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && am3Var.R())) {
                        kvbVar.a = childAt;
                        kvbVar.m = sl3Var;
                        kvbVar.b = imageReceiver;
                        kvbVar.g = (View) am3Var.getParent();
                        if (z2) {
                            kvbVar.l = imageReceiver;
                            boolean z3 = sl3Var.w;
                        }
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    if (dg2Var.getMessageObject().i1() == i) {
                        kvbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            kvbVar.c = dg2Var.b8;
                        } else {
                            kvbVar.c = dg2Var.getPhotoImage();
                        }
                        kvbVar.g = (View) dg2Var.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof do1) {
                    do1 do1Var = (do1) childAt;
                    if (do1Var.getMessageObject().i1() == i) {
                        kvbVar.a = childAt;
                        if (do1Var.getMessageObject().k.media.storyItem.noforwards) {
                            kvbVar.b = do1Var.getPhotoImage();
                        } else {
                            kvbVar.c = do1Var.getPhotoImage();
                        }
                        kvbVar.g = (View) do1Var.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if ((childAt instanceof d1b) && un9Var != null) {
                    d1b d1bVar = (d1b) childAt;
                    qh7 messageObject = d1bVar.getMessageObject();
                    if ((d1bVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.I4() && messageObject.i1() == i2 && messageObject.l.dialogId == j)) {
                        bn9 fastScroll = un9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        kvbVar.a = childAt;
                        kvbVar.c = d1bVar.c;
                        kvbVar.e = new jk8(d1bVar, fastScroll, iArr, (byte) 15);
                        kvbVar.g = (View) d1bVar.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof vuc) {
                    vuc vucVar = (vuc) childAt;
                    if (vucVar.getDialogId() == j) {
                        ge0 ge0Var = vucVar.a;
                        kvbVar.a = ge0Var;
                        kvbVar.m = vucVar.a0;
                        kvbVar.b = ge0Var.getImageReceiver();
                        kvbVar.g = (View) vucVar.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof yj9) {
                    yj9 yj9Var = (yj9) childAt;
                    yg0 yg0Var = yj9Var.h;
                    if (yj9Var.H != j) {
                        continue;
                    } else {
                        if (yg0Var != null && yg0Var.getImageReceiver() != null && yg0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (yj9Var.n == i2 && z) {
                            kvbVar.a = yg0Var;
                            kvbVar.c = yg0Var.getImageReceiver();
                            kvbVar.g = (View) yj9Var.getParent();
                            float alphaInternal = yj9Var.getAlphaInternal() * yj9Var.getAlpha();
                            kvbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                kvbVar.j = paint;
                                paint.setColor(d7c.u0(d7c.b5, yj9Var.getResourcesProvider()));
                            }
                            b(kvbVar);
                            return true;
                        } else if (!z) {
                            xj9 xj9Var = yj9Var.c;
                            kvbVar.a = xj9Var;
                            kvbVar.m = yj9Var.I;
                            kvbVar.b = xj9Var.getImageReceiver();
                            kvbVar.g = (View) yj9Var.getParent();
                            float alphaInternal2 = yj9Var.getAlphaInternal() * yj9Var.getAlpha();
                            kvbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                kvbVar.j = paint2;
                                paint2.setColor(d7c.u0(d7c.b5, yj9Var.getResourcesProvider()));
                            }
                            b(kvbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof ub9) {
                    ub9 ub9Var = (ub9) childAt;
                    if (ub9Var.getDialogId() == j) {
                        kvbVar.a = ub9Var;
                        kvbVar.m = ub9Var.y0;
                        kvbVar.b = ub9Var.n;
                        kvbVar.g = (View) ub9Var.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof pkb) {
                    pkb pkbVar = (pkb) childAt;
                    if (pkbVar.getPostInfo().b() == i2) {
                        kvbVar.a = pkbVar.getImageView();
                        kvbVar.m = pkbVar.getStoryAvatarParams();
                        kvbVar.c = pkbVar.getImageView().getImageReceiver();
                        kvbVar.g = (View) pkbVar.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else if (childAt instanceof ww6) {
                    ww6 ww6Var = (ww6) childAt;
                    if (ww6Var.getStoryItem() != null && ww6Var.getStoryItem().dialogId == j && ww6Var.getStoryItem().messageId == i) {
                        kvbVar.a = ww6Var.getAvatarImageView();
                        kvbVar.m = ww6Var.getStoryAvatarParams();
                        kvbVar.b = ww6Var.getAvatarImageView().getImageReceiver();
                        kvbVar.g = (View) ww6Var.getParent();
                        kvbVar.k = 1.0f;
                        b(kvbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                hvbVar = null;
            }
        }
        return false;
    }

    public cpb(x79 x79Var) {
        this.c = new int[2];
        this.b = x79Var;
        this.a = null;
    }
}
