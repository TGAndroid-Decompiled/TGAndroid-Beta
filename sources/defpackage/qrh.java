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
public final class qrh implements Parcelable.Creator {
    public final byte a;

    public qrh(byte b) {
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
                int z3 = e6h.z(parcel);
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
                                        e6h.y(parcel, readInt);
                                    } else {
                                        z8 = e6h.n(parcel, readInt);
                                    }
                                } else {
                                    z7 = e6h.n(parcel, readInt);
                                }
                            } else {
                                z6 = e6h.n(parcel, readInt);
                            }
                        } else {
                            z5 = e6h.n(parcel, readInt);
                        }
                    } else {
                        z4 = e6h.n(parcel, readInt);
                    }
                }
                e6h.m(parcel, z3);
                return new orh(z4, z5, z6, z7, z8);
            case 1:
                int z9 = e6h.z(parcel);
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
                                        e6h.y(parcel, readInt2);
                                    } else {
                                        i6 = e6h.u(parcel, readInt2);
                                    }
                                } else {
                                    j = e6h.w(parcel, readInt2);
                                }
                            } else {
                                i5 = e6h.u(parcel, readInt2);
                            }
                        } else {
                            i4 = e6h.u(parcel, readInt2);
                        }
                    } else {
                        i = e6h.u(parcel, readInt2);
                    }
                }
                e6h.m(parcel, z9);
                ?? obj = new Object();
                obj.a = i;
                obj.b = i4;
                obj.c = i5;
                obj.d = j;
                obj.e = i6;
                return obj;
            case 2:
                int z10 = e6h.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                zyf zyfVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            if (c3 != 3) {
                                if (c3 != 4) {
                                    if (c3 != 5) {
                                        e6h.y(parcel, readInt3);
                                    } else {
                                        zyfVar = (zyf) e6h.g(parcel, readInt3, zyf.CREATOR);
                                    }
                                } else {
                                    str4 = e6h.h(parcel, readInt3);
                                }
                            } else {
                                z11 = e6h.n(parcel, readInt3);
                            }
                        } else {
                            i7 = e6h.u(parcel, readInt3);
                        }
                    } else {
                        j2 = e6h.w(parcel, readInt3);
                    }
                }
                e6h.m(parcel, z10);
                return new kc6(j2, i7, z11, str4, zyfVar);
            case 3:
                int z12 = e6h.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    e6h.y(parcel, readInt4);
                                } else {
                                    commonWalletObject = (CommonWalletObject) e6h.g(parcel, readInt4, CommonWalletObject.CREATOR);
                                }
                            } else {
                                str5 = e6h.h(parcel, readInt4);
                            }
                        } else {
                            str = e6h.h(parcel, readInt4);
                        }
                    } else {
                        i3 = e6h.u(parcel, readInt4);
                    }
                }
                e6h.m(parcel, z12);
                return new c78(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = e6h.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        e6h.y(parcel, readInt5);
                    } else {
                        e6h.n(parcel, readInt5);
                    }
                }
                e6h.m(parcel, z13);
                return new Object();
            case 5:
                int z14 = e6h.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        e6h.y(parcel, readInt6);
                    } else {
                        z2 = e6h.n(parcel, readInt6);
                    }
                }
                e6h.m(parcel, z14);
                return new brh(z2);
            case 6:
                int z15 = e6h.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                aif[] aifVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = e6h.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = e6h.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = e6h.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = e6h.u(parcel, readInt7);
                            break;
                        case 5:
                            aifVarArr = (aif[]) e6h.k(parcel, readInt7, aif.CREATOR);
                            break;
                        case 6:
                            e6h.n(parcel, readInt7);
                            break;
                        default:
                            e6h.y(parcel, readInt7);
                            break;
                    }
                }
                e6h.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, aifVarArr);
            case 7:
                try {
                    return mb4.a(parcel.readInt());
                } catch (lb4 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = e6h.z(parcel);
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
                zyf zyfVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = e6h.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = e6h.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = e6h.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            e6h.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = e6h.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = e6h.u(parcel, readInt8);
                            break;
                        case 7:
                            f = e6h.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = e6h.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = e6h.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = e6h.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = e6h.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = e6h.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = e6h.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = e6h.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = e6h.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) e6h.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            zyfVar2 = (zyf) e6h.g(parcel, readInt8, zyf.CREATOR);
                            break;
                    }
                }
                e6h.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, zyfVar2);
            case 9:
                int z19 = e6h.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 != 2) {
                        if (c5 != 3) {
                            if (c5 != 4) {
                                e6h.y(parcel, readInt9);
                            } else {
                                str7 = e6h.h(parcel, readInt9);
                            }
                        } else {
                            i2 = e6h.u(parcel, readInt9);
                        }
                    } else {
                        str3 = e6h.h(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z19);
                return new p28(str3, i2, str7);
            case 10:
                int z20 = e6h.z(parcel);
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
                            str8 = e6h.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = e6h.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = e6h.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = e6h.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = e6h.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = e6h.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = e6h.h(parcel, readInt10);
                            break;
                        default:
                            e6h.y(parcel, readInt10);
                            break;
                    }
                }
                e6h.m(parcel, z20);
                return new hq9(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = e6h.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        e6h.y(parcel, readInt11);
                    } else {
                        str2 = e6h.h(parcel, readInt11);
                    }
                }
                e6h.m(parcel, z21);
                return new bj4(str2);
            case 12:
                int z22 = e6h.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        e6h.y(parcel, readInt12);
                    } else {
                        list = e6h.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                e6h.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = e6h.z(parcel);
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
                            i16 = e6h.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = e6h.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = e6h.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = e6h.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = e6h.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = e6h.n(parcel, readInt13);
                            break;
                        default:
                            e6h.y(parcel, readInt13);
                            break;
                    }
                }
                e6h.m(parcel, z23);
                return new lnf(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = e6h.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                ptg ptgVar = null;
                String str16 = null;
                rhg rhgVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            ptgVar = (ptg) e6h.g(parcel, readInt14, ptg.CREATOR);
                            break;
                        case 2:
                            j10 = e6h.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = e6h.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = e6h.h(parcel, readInt14);
                            break;
                        case 5:
                            rhgVar = (rhg) e6h.g(parcel, readInt14, rhg.CREATOR);
                            break;
                        case 6:
                            z27 = e6h.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = e6h.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = e6h.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = e6h.h(parcel, readInt14);
                            break;
                        default:
                            e6h.y(parcel, readInt14);
                            break;
                    }
                }
                e6h.m(parcel, z26);
                return new gth(ptgVar, j10, i18, str16, rhgVar, z27, i17, i19, str17);
            case 15:
                int z28 = e6h.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                e6h.y(parcel, readInt15);
                            } else {
                                z29 = e6h.n(parcel, readInt15);
                            }
                        } else {
                            z = e6h.n(parcel, readInt15);
                        }
                    } else {
                        arrayList = e6h.l(parcel, readInt15, LocationRequest.CREATOR);
                    }
                }
                e6h.m(parcel, z28);
                return new qq6(arrayList, z, z29);
            default:
                int z30 = e6h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        e6h.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) e6h.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                e6h.m(parcel, z30);
                ?? obj2 = new Object();
                obj2.a = pendingIntent;
                return obj2;
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new orh[i];
            case 1:
                return new noh[i];
            case 2:
                return new kc6[i];
            case 3:
                return new c78[i];
            case 4:
                return new arh[i];
            case 5:
                return new brh[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new mb4[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new p28[i];
            case 10:
                return new hq9[i];
            case 11:
                return new bj4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new lnf[i];
            case 14:
                return new gth[i];
            case 15:
                return new qq6[i];
            default:
                return new ki8[i];
        }
    }
}
