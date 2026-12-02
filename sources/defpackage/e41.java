package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.view.View;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import j$.util.Objects;
import java.util.ArrayList;
public final class e41 implements Parcelable.Creator {
    public static final e41 b = new e41((byte) 1);
    public final byte a;

    public e41(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        boolean z = false;
        sr2 sr2Var = null;
        r2 = null;
        Bundle bundle2 = null;
        Uri uri = null;
        Bundle bundle3 = null;
        ArrayList arrayList = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        String str = null;
        PendingIntent pendingIntent = null;
        switch (this.a) {
            case 0:
                Bundle readBundle = parcel.readBundle(e41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new f41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() == -204102970) {
                    int z2 = v4f.z(parcel);
                    while (parcel.dataPosition() < z2) {
                        int readInt = parcel.readInt();
                        char c = (char) readInt;
                        if (c != 1) {
                            if (c != 2) {
                                v4f.y(parcel, readInt);
                            } else {
                                z = v4f.n(parcel, readInt);
                            }
                        } else {
                            sr2Var = (sr2) v4f.g(parcel, readInt, sr2.CREATOR);
                        }
                    }
                    v4f.m(parcel, z2);
                    return new uo(sr2Var, z);
                }
                parcel.setDataPosition(dataPosition - 4);
                return uo.d;
            case 2:
                return new q9(parcel);
            case 3:
                ?? baseSavedState = new View.BaseSavedState(parcel);
                if (parcel.readByte() != 0) {
                    z = true;
                }
                baseSavedState.a = z;
                return baseSavedState;
            case 4:
                return new ie0(parcel);
            case 5:
                return new je0(parcel);
            case 6:
                int z3 = v4f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        v4f.y(parcel, readInt2);
                    } else {
                        z = v4f.n(parcel, readInt2);
                    }
                }
                v4f.m(parcel, z3);
                return new fk2(z);
            case 7:
                int z4 = v4f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    v4f.y(parcel, parcel.readInt());
                }
                v4f.m(parcel, z4);
                return new Object();
            case 8:
                int z5 = v4f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        v4f.y(parcel, readInt3);
                    } else {
                        z = v4f.n(parcel, readInt3);
                    }
                }
                v4f.m(parcel, z5);
                return new jk2(z);
            case 9:
                int z6 = v4f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        v4f.y(parcel, readInt4);
                    } else {
                        z = v4f.n(parcel, readInt4);
                    }
                }
                v4f.m(parcel, z6);
                return new pk2(z);
            case 10:
                int z7 = v4f.z(parcel);
                z23 z23Var = null;
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 != 1) {
                        if (c2 != 2) {
                            v4f.y(parcel, readInt5);
                        } else {
                            z23Var = (z23) v4f.g(parcel, readInt5, z23.CREATOR);
                        }
                    } else {
                        pendingIntent = (PendingIntent) v4f.g(parcel, readInt5, PendingIntent.CREATOR);
                    }
                }
                v4f.m(parcel, z7);
                return new t23(pendingIntent, z23Var);
            case 11:
                int z8 = v4f.z(parcel);
                String str2 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                String str3 = null;
                String str4 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str2 = v4f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = v4f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = v4f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = v4f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = v4f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) v4f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt6);
                            break;
                    }
                }
                v4f.m(parcel, z8);
                return new x23(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z9 = v4f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            v4f.y(parcel, readInt7);
                        } else {
                            bundle8 = v4f.a(parcel, readInt7);
                        }
                    } else {
                        str = v4f.h(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z9);
                return new z23(str, bundle8);
            case 13:
                int z10 = v4f.z(parcel);
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                String str8 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str5 = v4f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = v4f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = v4f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = v4f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = v4f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = v4f.h(parcel, readInt8);
                            break;
                        default:
                            v4f.y(parcel, readInt8);
                            break;
                    }
                }
                v4f.m(parcel, z10);
                return new g43(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z11 = v4f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        v4f.y(parcel, readInt9);
                    } else {
                        bundle5 = v4f.a(parcel, readInt9);
                    }
                }
                v4f.m(parcel, z11);
                return new d53(bundle5);
            case 15:
                return new it3(parcel);
            case 16:
                return new ht3(parcel);
            case 17:
                int z12 = v4f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        v4f.y(parcel, readInt10);
                    } else {
                        bundle4 = v4f.a(parcel, readInt10);
                    }
                }
                v4f.m(parcel, z12);
                return new o94(bundle4);
            case 18:
                ?? obj = new Object();
                obj.a = parcel.readString();
                obj.b = parcel.readInt();
                return obj;
            case 19:
                ?? obj2 = new Object();
                obj2.e = null;
                obj2.f = new ArrayList();
                obj2.h = new ArrayList();
                obj2.a = parcel.createStringArrayList();
                obj2.b = parcel.createStringArrayList();
                obj2.c = (ie0[]) parcel.createTypedArray(ie0.CREATOR);
                obj2.d = parcel.readInt();
                obj2.e = parcel.readString();
                obj2.f = parcel.createStringArrayList();
                obj2.h = parcel.createTypedArrayList(je0.CREATOR);
                obj2.n = parcel.createTypedArrayList(ys4.CREATOR);
                return obj2;
            case 20:
                return new ot4(parcel);
            case 21:
                int z13 = v4f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    v4f.y(parcel, readInt11);
                                } else {
                                    resultReceiver2 = (ResultReceiver) v4f.g(parcel, readInt11, ResultReceiver.CREATOR);
                                }
                            } else {
                                str9 = v4f.h(parcel, readInt11);
                            }
                        } else {
                            bundle11 = v4f.a(parcel, readInt11);
                        }
                    } else {
                        arrayList = v4f.l(parcel, readInt11, g43.CREATOR);
                    }
                }
                v4f.m(parcel, z13);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z14 = v4f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        v4f.y(parcel, readInt12);
                    } else {
                        bundle3 = v4f.a(parcel, readInt12);
                    }
                }
                v4f.m(parcel, z14);
                return new ws5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new hv5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                ?? obj3 = new Object();
                obj3.a = parcel.readInt();
                obj3.b = parcel.readInt();
                if (parcel.readInt() == 1) {
                    z = true;
                }
                obj3.c = z;
                return obj3;
            case 25:
                return new Parcelable(parcel) {
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new e41((byte) 25);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 26:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle o = hic.o(mediaDescription.getExtras());
                if (o != null) {
                    try {
                        Bundle bundle12 = new Bundle(o);
                        Uri uri2 = (Uri) bundle12.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri2 != null) {
                            if (!bundle12.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle12.size() != 2) {
                                bundle12.remove("android.support.v4.media.description.MEDIA_URI");
                                bundle12.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            bundle = bundle2;
                            uri = uri2;
                        }
                        bundle2 = bundle12;
                        bundle = bundle2;
                        uri = uri2;
                    } catch (RuntimeException e) {
                        bmd.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                kw6 kw6Var = new kw6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                kw6Var.s = mediaDescription;
                return kw6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new mx6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f41[i];
            case 1:
                return new uo[i];
            case 2:
                return new q9[i];
            case 3:
                return new pq[i];
            case 4:
                return new ie0[i];
            case 5:
                return new je0[i];
            case 6:
                return new fk2[i];
            case 7:
                return new ik2[i];
            case 8:
                return new jk2[i];
            case 9:
                return new pk2[i];
            case 10:
                return new t23[i];
            case 11:
                return new x23[i];
            case 12:
                return new z23[i];
            case 13:
                return new g43[i];
            case 14:
                return new d53[i];
            case 15:
                return new it3[i];
            case 16:
                return new ht3[i];
            case 17:
                return new o94[i];
            case 18:
                return new ys4[i];
            case 19:
                return new et4[i];
            case 20:
                return new ot4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new ws5[i];
            case 23:
                return new hv5[i];
            case 24:
                return new u86[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new kw6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new mx6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
