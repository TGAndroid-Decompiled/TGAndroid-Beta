package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class cn extends eo {
    public final byte b;

    public cn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                dn dnVar = (dn) obj;
                if (dnVar.e != f) {
                    dnVar.e = f;
                    dnVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((mh3) obj).setClipProgress(f);
                return;
            case 5:
                ((x21) obj).setInOutOffset(f);
                return;
            case 6:
                bw1.Ed = (int) f;
                return;
            case 7:
                ((ld2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((o87) obj).d = f;
                return;
            case 9:
                ((q52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((qw8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                r69 r69Var = (r69) obj;
                r69Var.H = f;
                r69Var.c();
                r69Var.invalidateSelf();
                return;
            case 13:
                r69 r69Var2 = (r69) obj;
                r69Var2.I = f;
                r69Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                o3a o3aVar = (o3a) obj;
                if (o3aVar.a != f) {
                    o3aVar.a = f;
                    SecretMediaViewer secretMediaViewer = o3aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (o3aVar.b) {
                        tra traVar = secretMediaViewer.R;
                        traVar.setPivotX(traVar.getWidth());
                        tra traVar2 = secretMediaViewer.R;
                        traVar2.setPivotY(traVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        tlc tlcVar = secretMediaViewer.P;
                        if (tlcVar.y != f2) {
                            tlcVar.y = f2;
                            tlcVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (o3aVar.c) {
                        o3aVar.setTranslationY((1.0f - f) * ol.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                tqb tqbVar = (tqb) obj;
                tqbVar.setAnimationProgress(f);
                tqbVar.invalidate();
                return;
            case 18:
                uqb uqbVar = (uqb) obj;
                uqb.a(uqbVar, f);
                uqbVar.invalidate();
                return;
            case 19:
                srb srbVar = (srb) obj;
                srb.a(srbVar, f);
                srbVar.invalidate();
                return;
            default:
                ((xhc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((dn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((mh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((x21) obj).inOutOffset);
            case 6:
                return Float.valueOf(bw1.Ed);
            case 7:
                return Float.valueOf(((ld2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((o87) obj).d);
            case 9:
                return Float.valueOf(((q52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((qw8) obj).T);
            case 12:
                return Float.valueOf(((r69) obj).H);
            case 13:
                return Float.valueOf(((r69) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((o3a) obj).a);
            case 17:
                return Float.valueOf(((tqb) obj).s);
            case 18:
                return Float.valueOf(((uqb) obj).h);
            case 19:
                return Float.valueOf(((srb) obj).f);
            default:
                return Float.valueOf(((xhc) obj).u1);
        }
    }
}
