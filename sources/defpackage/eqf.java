package defpackage;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.List;
public final class eqf implements Parcelable.Creator {
    public final byte a;

    public eqf(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = w3f.z(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c != 4) {
                                    if (c != 5) {
                                        w3f.y(parcel, readInt);
                                    } else {
                                        z8 = w3f.n(parcel, readInt);
                                    }
                                } else {
                                    z7 = w3f.n(parcel, readInt);
                                }
                            } else {
                                z6 = w3f.n(parcel, readInt);
                            }
                        } else {
                            z5 = w3f.n(parcel, readInt);
                        }
                    } else {
                        z4 = w3f.n(parcel, readInt);
                    }
                }
                w3f.m(parcel, z3);
                return new cqf(z4, z5, z6, z7, z8);
            case 1:
                int z9 = w3f.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 != 2) {
                        if (c2 != 3) {
                            if (c2 != 4) {
                                if (c2 != 5) {
                                    if (c2 != 6) {
                                        w3f.y(parcel, readInt2);
                                    } else {
                                        i6 = w3f.u(parcel, readInt2);
                                    }
                                } else {
                                    j = w3f.w(parcel, readInt2);
                                }
                            } else {
                                i5 = w3f.u(parcel, readInt2);
                            }
                        } else {
                            i4 = w3f.u(parcel, readInt2);
                        }
                    } else {
                        i = w3f.u(parcel, readInt2);
                    }
                }
                w3f.m(parcel, z9);
                ?? obj = new Object();
                obj.a = i;
                obj.b = i4;
                obj.c = i5;
                obj.d = j;
                obj.e = i6;
                return obj;
            case 2:
                int z10 = w3f.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                kxd kxdVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            if (c3 != 3) {
                                if (c3 != 4) {
                                    if (c3 != 5) {
                                        w3f.y(parcel, readInt3);
                                    } else {
                                        kxdVar = (kxd) w3f.g(parcel, readInt3, kxd.CREATOR);
                                    }
                                } else {
                                    str4 = w3f.h(parcel, readInt3);
                                }
                            } else {
                                z11 = w3f.n(parcel, readInt3);
                            }
                        } else {
                            i7 = w3f.u(parcel, readInt3);
                        }
                    } else {
                        j2 = w3f.w(parcel, readInt3);
                    }
                }
                w3f.m(parcel, z10);
                return new r26(j2, i7, z11, str4, kxdVar);
            case 3:
                int z12 = w3f.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    w3f.y(parcel, readInt4);
                                } else {
                                    commonWalletObject = (CommonWalletObject) w3f.g(parcel, readInt4, CommonWalletObject.CREATOR);
                                }
                            } else {
                                str5 = w3f.h(parcel, readInt4);
                            }
                        } else {
                            str = w3f.h(parcel, readInt4);
                        }
                    } else {
                        i3 = w3f.u(parcel, readInt4);
                    }
                }
                w3f.m(parcel, z12);
                return new nv7(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = w3f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        w3f.y(parcel, readInt5);
                    } else {
                        w3f.n(parcel, readInt5);
                    }
                }
                w3f.m(parcel, z13);
                return new Object();
            case 5:
                int z14 = w3f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        w3f.y(parcel, readInt6);
                    } else {
                        z2 = w3f.n(parcel, readInt6);
                    }
                }
                w3f.m(parcel, z14);
                return new ppf(z2);
            case 6:
                int z15 = w3f.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                ggd[] ggdVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = w3f.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = w3f.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = w3f.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = w3f.u(parcel, readInt7);
                            break;
                        case 5:
                            ggdVarArr = (ggd[]) w3f.k(parcel, readInt7, ggd.CREATOR);
                            break;
                        case 6:
                            w3f.n(parcel, readInt7);
                            break;
                        default:
                            w3f.y(parcel, readInt7);
                            break;
                    }
                }
                w3f.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, ggdVarArr);
            case 7:
                try {
                    return y54.a(parcel.readInt());
                } catch (x54 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = w3f.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i11 = 102;
                long j7 = 3600000;
                int i12 = Integer.MAX_VALUE;
                boolean z17 = false;
                int i13 = 0;
                int i14 = 0;
                boolean z18 = false;
                String str6 = null;
                kxd kxdVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = w3f.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = w3f.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = w3f.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            w3f.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = w3f.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = w3f.u(parcel, readInt8);
                            break;
                        case 7:
                            f = w3f.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = w3f.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = w3f.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = w3f.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = w3f.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = w3f.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = w3f.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = w3f.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = w3f.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) w3f.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            kxdVar2 = (kxd) w3f.g(parcel, readInt8, kxd.CREATOR);
                            break;
                    }
                }
                w3f.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, kxdVar2);
            case 9:
                int z19 = w3f.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 != 2) {
                        if (c5 != 3) {
                            if (c5 != 4) {
                                w3f.y(parcel, readInt9);
                            } else {
                                str7 = w3f.h(parcel, readInt9);
                            }
                        } else {
                            i2 = w3f.u(parcel, readInt9);
                        }
                    } else {
                        str3 = w3f.h(parcel, readInt9);
                    }
                }
                w3f.m(parcel, z19);
                return new zq7(str3, i2, str7);
            case 10:
                int z20 = w3f.z(parcel);
                int i15 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str8 = w3f.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = w3f.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = w3f.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = w3f.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = w3f.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = w3f.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = w3f.h(parcel, readInt10);
                            break;
                        default:
                            w3f.y(parcel, readInt10);
                            break;
                    }
                }
                w3f.m(parcel, z20);
                return new qd9(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = w3f.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        w3f.y(parcel, readInt11);
                    } else {
                        str2 = w3f.h(parcel, readInt11);
                    }
                }
                w3f.m(parcel, z21);
                return new pc4(str2);
            case 12:
                int z22 = w3f.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        w3f.y(parcel, readInt12);
                    } else {
                        list = w3f.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                w3f.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = w3f.z(parcel);
                int i16 = 0;
                boolean z24 = false;
                boolean z25 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i16 = w3f.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = w3f.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = w3f.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = w3f.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = w3f.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = w3f.n(parcel, readInt13);
                            break;
                        default:
                            w3f.y(parcel, readInt13);
                            break;
                    }
                }
                w3f.m(parcel, z23);
                return new vld(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = w3f.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                dse dseVar = null;
                String str16 = null;
                ege egeVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            dseVar = (dse) w3f.g(parcel, readInt14, dse.CREATOR);
                            break;
                        case 2:
                            j10 = w3f.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = w3f.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = w3f.h(parcel, readInt14);
                            break;
                        case 5:
                            egeVar = (ege) w3f.g(parcel, readInt14, ege.CREATOR);
                            break;
                        case 6:
                            z27 = w3f.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = w3f.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = w3f.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = w3f.h(parcel, readInt14);
                            break;
                        default:
                            w3f.y(parcel, readInt14);
                            break;
                    }
                }
                w3f.m(parcel, z26);
                return new urf(dseVar, j10, i18, str16, egeVar, z27, i17, i19, str17);
            case 15:
                int z28 = w3f.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                w3f.y(parcel, readInt15);
                            } else {
                                z29 = w3f.n(parcel, readInt15);
                            }
                        } else {
                            z = w3f.n(parcel, readInt15);
                        }
                    } else {
                        arrayList = w3f.l(parcel, readInt15, LocationRequest.CREATOR);
                    }
                }
                w3f.m(parcel, z28);
                return new ug6(arrayList, z, z29);
            default:
                int z30 = w3f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        w3f.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) w3f.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                w3f.m(parcel, z30);
                ?? obj2 = new Object();
                obj2.a = pendingIntent;
                return obj2;
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cqf[i];
            case 1:
                return new cnf[i];
            case 2:
                return new r26[i];
            case 3:
                return new nv7[i];
            case 4:
                return new opf[i];
            case 5:
                return new ppf[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new y54[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new zq7[i];
            case 10:
                return new qd9[i];
            case 11:
                return new pc4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new vld[i];
            case 14:
                return new urf[i];
            case 15:
                return new ug6[i];
            default:
                return new b68[i];
        }
    }
}
