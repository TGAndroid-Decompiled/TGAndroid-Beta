package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
public final class f94 {
    public static final String[] E;
    public static final int[] F;
    public static final byte[] G;
    public static final c94 H;
    public static final c94[][] I;
    public static final c94[] J;
    public static final HashMap[] K;
    public static final HashMap[] L;
    public static final HashSet M;
    public static final HashMap N;
    public static final Charset O;
    public static final byte[] P;
    public static final byte[] Q;
    public String a;
    public FileDescriptor b;
    public AssetManager.AssetInputStream c;
    public int d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public static final boolean m = Log.isLoggable("ExifInterface", 3);
    public static final List n = Arrays.asList(1, 6, 3, 8);
    public static final List o = Arrays.asList(2, 7, 4, 5);
    public static final int[] p = {8, 8, 8};
    public static final int[] q = {8};
    public static final byte[] r = {-1, -40, -1};
    public static final byte[] s = {102, 116, 121, 112};
    public static final byte[] t = {109, 105, 102, 49};
    public static final byte[] u = {104, 101, 105, 99};
    public static final byte[] v = {79, 76, 89, 77, 80, 0};
    public static final byte[] w = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] x = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] y = {101, 88, 73, 102};
    public static final byte[] z = {73, 72, 68, 82};
    public static final byte[] A = {73, 69, 78, 68};
    public static final byte[] B = {82, 73, 70, 70};
    public static final byte[] C = {87, 69, 66, 80};
    public static final byte[] D = {69, 88, 73, 70};

    static {
        c94[] c94VarArr;
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        E = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        F = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        G = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        c94[] c94VarArr2 = {new c94("NewSubfileType", 254, 4), new c94("SubfileType", 255, 4), new c94(256, 3, 4, "ImageWidth"), new c94(257, 3, 4, "ImageLength"), new c94("BitsPerSample", 258, 3), new c94("Compression", 259, 3), new c94("PhotometricInterpretation", 262, 3), new c94("ImageDescription", 270, 2), new c94("Make", 271, 2), new c94("Model", 272, 2), new c94(273, 3, 4, "StripOffsets"), new c94("Orientation", 274, 3), new c94("SamplesPerPixel", 277, 3), new c94(278, 3, 4, "RowsPerStrip"), new c94(279, 3, 4, "StripByteCounts"), new c94("XResolution", 282, 5), new c94("YResolution", 283, 5), new c94("PlanarConfiguration", 284, 3), new c94("ResolutionUnit", 296, 3), new c94("TransferFunction", 301, 3), new c94("Software", 305, 2), new c94("DateTime", 306, 2), new c94("Artist", 315, 2), new c94("WhitePoint", 318, 5), new c94("PrimaryChromaticities", 319, 5), new c94("SubIFDPointer", 330, 4), new c94("JPEGInterchangeFormat", 513, 4), new c94("JPEGInterchangeFormatLength", 514, 4), new c94("YCbCrCoefficients", 529, 5), new c94("YCbCrSubSampling", 530, 3), new c94("YCbCrPositioning", 531, 3), new c94("ReferenceBlackWhite", 532, 5), new c94("Copyright", 33432, 2), new c94("ExifIFDPointer", 34665, 4), new c94("GPSInfoIFDPointer", 34853, 4), new c94("SensorTopBorder", 4, 4), new c94("SensorLeftBorder", 5, 4), new c94("SensorBottomBorder", 6, 4), new c94("SensorRightBorder", 7, 4), new c94("ISO", 23, 3), new c94("JpgFromRaw", 46, 7), new c94("Xmp", 700, 1)};
        H = new c94("StripOffsets", 273, 3);
        I = new c94[][]{c94VarArr2, new c94[]{new c94("ExposureTime", 33434, 5), new c94("FNumber", 33437, 5), new c94("ExposureProgram", 34850, 3), new c94("SpectralSensitivity", 34852, 2), new c94("PhotographicSensitivity", 34855, 3), new c94("OECF", 34856, 7), new c94("SensitivityType", 34864, 3), new c94("StandardOutputSensitivity", 34865, 4), new c94("RecommendedExposureIndex", 34866, 4), new c94("ISOSpeed", 34867, 4), new c94("ISOSpeedLatitudeyyy", 34868, 4), new c94("ISOSpeedLatitudezzz", 34869, 4), new c94("ExifVersion", 36864, 2), new c94("DateTimeOriginal", 36867, 2), new c94("DateTimeDigitized", 36868, 2), new c94("OffsetTime", 36880, 2), new c94("OffsetTimeOriginal", 36881, 2), new c94("OffsetTimeDigitized", 36882, 2), new c94("ComponentsConfiguration", 37121, 7), new c94("CompressedBitsPerPixel", 37122, 5), new c94("ShutterSpeedValue", 37377, 10), new c94("ApertureValue", 37378, 5), new c94("BrightnessValue", 37379, 10), new c94("ExposureBiasValue", 37380, 10), new c94("MaxApertureValue", 37381, 5), new c94("SubjectDistance", 37382, 5), new c94("MeteringMode", 37383, 3), new c94("LightSource", 37384, 3), new c94("Flash", 37385, 3), new c94("FocalLength", 37386, 5), new c94("SubjectArea", 37396, 3), new c94("MakerNote", 37500, 7), new c94("UserComment", 37510, 7), new c94("SubSecTime", 37520, 2), new c94("SubSecTimeOriginal", 37521, 2), new c94("SubSecTimeDigitized", 37522, 2), new c94("FlashpixVersion", 40960, 7), new c94("ColorSpace", 40961, 3), new c94(40962, 3, 4, "PixelXDimension"), new c94(40963, 3, 4, "PixelYDimension"), new c94("RelatedSoundFile", 40964, 2), new c94("InteroperabilityIFDPointer", 40965, 4), new c94("FlashEnergy", 41483, 5), new c94("SpatialFrequencyResponse", 41484, 7), new c94("FocalPlaneXResolution", 41486, 5), new c94("FocalPlaneYResolution", 41487, 5), new c94("FocalPlaneResolutionUnit", 41488, 3), new c94("SubjectLocation", 41492, 3), new c94("ExposureIndex", 41493, 5), new c94("SensingMethod", 41495, 3), new c94("FileSource", 41728, 7), new c94("SceneType", 41729, 7), new c94("CFAPattern", 41730, 7), new c94("CustomRendered", 41985, 3), new c94("ExposureMode", 41986, 3), new c94("WhiteBalance", 41987, 3), new c94("DigitalZoomRatio", 41988, 5), new c94("FocalLengthIn35mmFilm", 41989, 3), new c94("SceneCaptureType", 41990, 3), new c94("GainControl", 41991, 3), new c94("Contrast", 41992, 3), new c94("Saturation", 41993, 3), new c94("Sharpness", 41994, 3), new c94("DeviceSettingDescription", 41995, 7), new c94("SubjectDistanceRange", 41996, 3), new c94("ImageUniqueID", 42016, 2), new c94("CameraOwnerName", 42032, 2), new c94("BodySerialNumber", 42033, 2), new c94("LensSpecification", 42034, 5), new c94("LensMake", 42035, 2), new c94("LensModel", 42036, 2), new c94("Gamma", 42240, 5), new c94("DNGVersion", 50706, 1), new c94(50720, 3, 4, "DefaultCropSize")}, new c94[]{new c94("GPSVersionID", 0, 1), new c94("GPSLatitudeRef", 1, 2), new c94(2, 5, 10, "GPSLatitude"), new c94("GPSLongitudeRef", 3, 2), new c94(4, 5, 10, "GPSLongitude"), new c94("GPSAltitudeRef", 5, 1), new c94("GPSAltitude", 6, 5), new c94("GPSTimeStamp", 7, 5), new c94("GPSSatellites", 8, 2), new c94("GPSStatus", 9, 2), new c94("GPSMeasureMode", 10, 2), new c94("GPSDOP", 11, 5), new c94("GPSSpeedRef", 12, 2), new c94("GPSSpeed", 13, 5), new c94("GPSTrackRef", 14, 2), new c94("GPSTrack", 15, 5), new c94("GPSImgDirectionRef", 16, 2), new c94("GPSImgDirection", 17, 5), new c94("GPSMapDatum", 18, 2), new c94("GPSDestLatitudeRef", 19, 2), new c94("GPSDestLatitude", 20, 5), new c94("GPSDestLongitudeRef", 21, 2), new c94("GPSDestLongitude", 22, 5), new c94("GPSDestBearingRef", 23, 2), new c94("GPSDestBearing", 24, 5), new c94("GPSDestDistanceRef", 25, 2), new c94("GPSDestDistance", 26, 5), new c94("GPSProcessingMethod", 27, 7), new c94("GPSAreaInformation", 28, 7), new c94("GPSDateStamp", 29, 2), new c94("GPSDifferential", 30, 3), new c94("GPSHPositioningError", 31, 5)}, new c94[]{new c94("InteroperabilityIndex", 1, 2)}, new c94[]{new c94("NewSubfileType", 254, 4), new c94("SubfileType", 255, 4), new c94(256, 3, 4, "ThumbnailImageWidth"), new c94(257, 3, 4, "ThumbnailImageLength"), new c94("BitsPerSample", 258, 3), new c94("Compression", 259, 3), new c94("PhotometricInterpretation", 262, 3), new c94("ImageDescription", 270, 2), new c94("Make", 271, 2), new c94("Model", 272, 2), new c94(273, 3, 4, "StripOffsets"), new c94("ThumbnailOrientation", 274, 3), new c94("SamplesPerPixel", 277, 3), new c94(278, 3, 4, "RowsPerStrip"), new c94(279, 3, 4, "StripByteCounts"), new c94("XResolution", 282, 5), new c94("YResolution", 283, 5), new c94("PlanarConfiguration", 284, 3), new c94("ResolutionUnit", 296, 3), new c94("TransferFunction", 301, 3), new c94("Software", 305, 2), new c94("DateTime", 306, 2), new c94("Artist", 315, 2), new c94("WhitePoint", 318, 5), new c94("PrimaryChromaticities", 319, 5), new c94("SubIFDPointer", 330, 4), new c94("JPEGInterchangeFormat", 513, 4), new c94("JPEGInterchangeFormatLength", 514, 4), new c94("YCbCrCoefficients", 529, 5), new c94("YCbCrSubSampling", 530, 3), new c94("YCbCrPositioning", 531, 3), new c94("ReferenceBlackWhite", 532, 5), new c94("Copyright", 33432, 2), new c94("ExifIFDPointer", 34665, 4), new c94("GPSInfoIFDPointer", 34853, 4), new c94("DNGVersion", 50706, 1), new c94(50720, 3, 4, "DefaultCropSize")}, c94VarArr2, new c94[]{new c94("ThumbnailImage", 256, 7), new c94("CameraSettingsIFDPointer", 8224, 4), new c94("ImageProcessingIFDPointer", 8256, 4)}, new c94[]{new c94("PreviewImageStart", 257, 4), new c94("PreviewImageLength", 258, 4)}, new c94[]{new c94("AspectFrame", 4371, 3)}, new c94[]{new c94("ColorSpace", 55, 3)}};
        J = new c94[]{new c94("SubIFDPointer", 330, 4), new c94("ExifIFDPointer", 34665, 4), new c94("GPSInfoIFDPointer", 34853, 4), new c94("InteroperabilityIFDPointer", 40965, 4), new c94("CameraSettingsIFDPointer", 8224, 1), new c94("ImageProcessingIFDPointer", 8256, 1)};
        K = new HashMap[10];
        L = new HashMap[10];
        M = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        N = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        O = forName;
        P = "Exif\u0000\u0000".getBytes(forName);
        Q = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            c94[][] c94VarArr3 = I;
            if (i < c94VarArr3.length) {
                K[i] = new HashMap();
                L[i] = new HashMap();
                for (c94 c94Var : c94VarArr3[i]) {
                    K[i].put(Integer.valueOf(c94Var.a), c94Var);
                    L[i].put(c94Var.b, c94Var);
                }
                i++;
            } else {
                HashMap hashMap = N;
                c94[] c94VarArr4 = J;
                hashMap.put(Integer.valueOf(c94VarArr4[0].a), 5);
                hashMap.put(Integer.valueOf(c94VarArr4[1].a), 1);
                hashMap.put(Integer.valueOf(c94VarArr4[2].a), 2);
                hashMap.put(Integer.valueOf(c94VarArr4[3].a), 3);
                hashMap.put(Integer.valueOf(c94VarArr4[4].a), 7);
                hashMap.put(Integer.valueOf(c94VarArr4[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
        }
    }

    public f94(InputStream inputStream) {
        c94[][] c94VarArr = I;
        this.e = new HashMap[c94VarArr.length];
        this.f = new HashSet(c94VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.a = null;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.c = (AssetManager.AssetInputStream) inputStream;
                this.b = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    try {
                        g94.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                        this.c = null;
                        this.b = fileInputStream.getFD();
                    } catch (Exception unused) {
                        if (m) {
                            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                        }
                    }
                }
                this.c = null;
                this.b = null;
            }
            q(inputStream);
            return;
        }
        i3g.j("inputStream cannot be null");
        throw null;
    }

    public static ByteOrder t(a94 a94Var) {
        short readShort = a94Var.readShort();
        boolean z2 = m;
        if (readShort != 18761) {
            if (readShort == 19789) {
                if (z2) {
                    Log.d("ExifInterface", "readExifSegment: Byte Align MM");
                }
                return ByteOrder.BIG_ENDIAN;
            }
            bs3.c(Integer.toHexString(readShort), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align II");
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    public final void A() {
        y(0, 5);
        y(0, 4);
        y(5, 4);
        HashMap[] hashMapArr = this.e;
        b94 b94Var = (b94) hashMapArr[1].get("PixelXDimension");
        b94 b94Var2 = (b94) hashMapArr[1].get("PixelYDimension");
        if (b94Var != null && b94Var2 != null) {
            hashMapArr[0].put("ImageWidth", b94Var);
            hashMapArr[0].put("ImageLength", b94Var2);
        }
        if (hashMapArr[4].isEmpty() && p(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!p(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        w(0, "ThumbnailOrientation", "Orientation");
        w(0, "ThumbnailImageLength", "ImageLength");
        w(0, "ThumbnailImageWidth", "ImageWidth");
        w(5, "ThumbnailOrientation", "Orientation");
        w(5, "ThumbnailImageLength", "ImageLength");
        w(5, "ThumbnailImageWidth", "ImageWidth");
        w(4, "Orientation", "ThumbnailOrientation");
        w(4, "ImageLength", "ThumbnailImageLength");
        w(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void a() {
        String b = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.e;
        if (b != null && b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = b.concat("\u0000").getBytes(O);
            hashMap.put("DateTime", new b94(2, bytes.length, bytes));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", b94.a(0L, this.g));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", b94.a(0L, this.g));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", b94.a(0L, this.g));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", b94.a(0L, this.g));
        }
    }

    public final String b(String str) {
        b94 d = d(str);
        if (d != null) {
            int i = d.a;
            if (!M.contains(str)) {
                return d.f(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                d94[] d94VarArr = (d94[]) d.g(this.g);
                if (d94VarArr != null && d94VarArr.length == 3) {
                    d94 d94Var = d94VarArr[0];
                    Integer valueOf = Integer.valueOf((int) (((float) d94Var.a) / ((float) d94Var.b)));
                    d94 d94Var2 = d94VarArr[1];
                    Integer valueOf2 = Integer.valueOf((int) (((float) d94Var2.a) / ((float) d94Var2.b)));
                    d94 d94Var3 = d94VarArr[2];
                    return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) d94Var3.a) / ((float) d94Var3.b))));
                }
                Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(d94VarArr));
                return null;
            }
            try {
                return Double.toString(d.d(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c() {
        b94 d = d("Orientation");
        if (d != null) {
            try {
                return d.e(this.g);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
        return 1;
    }

    public final b94 d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (m) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < I.length; i++) {
            b94 b94Var = (b94) this.e[i].get(str);
            if (b94Var != null) {
                return b94Var;
            }
        }
        return null;
    }

    public final void e(e94 e94Var) {
        String str;
        String str2;
        String str3;
        int i;
        if (Build.VERSION.SDK_INT >= 28) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    h94.a(mediaMetadataRetriever, new z84(e94Var));
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                    String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                    if ("yes".equals(extractMetadata3)) {
                        str = mediaMetadataRetriever.extractMetadata(29);
                        str2 = mediaMetadataRetriever.extractMetadata(30);
                        str3 = mediaMetadataRetriever.extractMetadata(31);
                    } else if ("yes".equals(extractMetadata4)) {
                        str = mediaMetadataRetriever.extractMetadata(18);
                        str2 = mediaMetadataRetriever.extractMetadata(19);
                        str3 = mediaMetadataRetriever.extractMetadata(24);
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    HashMap[] hashMapArr = this.e;
                    if (str != null) {
                        hashMapArr[0].put("ImageWidth", b94.c(Integer.parseInt(str), this.g));
                    }
                    if (str2 != null) {
                        hashMapArr[0].put("ImageLength", b94.c(Integer.parseInt(str2), this.g));
                    }
                    if (str3 != null) {
                        int parseInt = Integer.parseInt(str3);
                        if (parseInt != 90) {
                            if (parseInt != 180) {
                                if (parseInt != 270) {
                                    i = 1;
                                } else {
                                    i = 8;
                                }
                            } else {
                                i = 3;
                            }
                        } else {
                            i = 6;
                        }
                        hashMapArr[0].put("Orientation", b94.c(i, this.g));
                    }
                    if (extractMetadata != null && extractMetadata2 != null) {
                        int parseInt2 = Integer.parseInt(extractMetadata);
                        int parseInt3 = Integer.parseInt(extractMetadata2);
                        if (parseInt3 > 6) {
                            e94Var.b(parseInt2);
                            byte[] bArr = new byte[6];
                            if (e94Var.read(bArr) == 6) {
                                int i2 = parseInt2 + 6;
                                int i3 = parseInt3 - 6;
                                if (Arrays.equals(bArr, P)) {
                                    byte[] bArr2 = new byte[i3];
                                    if (e94Var.read(bArr2) == i3) {
                                        this.i = i2;
                                        u(0, bArr2);
                                    } else {
                                        throw new IOException("Can't read exif");
                                    }
                                } else {
                                    throw new IOException("Invalid identifier");
                                }
                            } else {
                                throw new IOException("Can't read identifier");
                            }
                        } else {
                            throw new IOException("Invalid exif length");
                        }
                    }
                    if (m) {
                        Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
                    }
                    return;
                } catch (RuntimeException unused) {
                    throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
                }
            } finally {
                mediaMetadataRetriever.release();
            }
        }
        xwf.c("Reading EXIF from HEIF files is supported from SDK 28 and above");
    }

    public final void f(defpackage.a94 r23, int r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f94.f(a94, int, int):void");
    }

    public final int g(java.io.BufferedInputStream r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f94.g(java.io.BufferedInputStream):int");
    }

    public final void h(e94 e94Var) {
        int i;
        int i2;
        k(e94Var);
        HashMap[] hashMapArr = this.e;
        b94 b94Var = (b94) hashMapArr[1].get("MakerNote");
        if (b94Var != null) {
            e94 e94Var2 = new e94(b94Var.d);
            e94Var2.b = this.g;
            byte[] bArr = v;
            byte[] bArr2 = new byte[bArr.length];
            e94Var2.readFully(bArr2);
            e94Var2.b(0L);
            byte[] bArr3 = w;
            byte[] bArr4 = new byte[bArr3.length];
            e94Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                e94Var2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                e94Var2.b(12L);
            }
            v(e94Var2, 6);
            b94 b94Var2 = (b94) hashMapArr[7].get("PreviewImageStart");
            b94 b94Var3 = (b94) hashMapArr[7].get("PreviewImageLength");
            if (b94Var2 != null && b94Var3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", b94Var2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", b94Var3);
            }
            b94 b94Var4 = (b94) hashMapArr[8].get("AspectFrame");
            if (b94Var4 != null) {
                int[] iArr = (int[]) b94Var4.g(this.g);
                if (iArr != null && iArr.length == 4) {
                    int i3 = iArr[2];
                    int i4 = iArr[0];
                    if (i3 > i4 && (i = iArr[3]) > (i2 = iArr[1])) {
                        int i5 = (i3 - i4) + 1;
                        int i6 = (i - i2) + 1;
                        if (i5 < i6) {
                            int i7 = i5 + i6;
                            i6 = i7 - i6;
                            i5 = i7 - i6;
                        }
                        b94 c = b94.c(i5, this.g);
                        b94 c2 = b94.c(i6, this.g);
                        hashMapArr[0].put("ImageWidth", c);
                        hashMapArr[0].put("ImageLength", c2);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    public final void i(a94 a94Var) {
        if (m) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + a94Var);
        }
        a94Var.b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = x;
        a94Var.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = a94Var.readInt();
                byte[] bArr2 = new byte[4];
                if (a94Var.read(bArr2) == 4) {
                    int i = length + 8;
                    if (i == 16 && !Arrays.equals(bArr2, z)) {
                        throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                    }
                    if (Arrays.equals(bArr2, A)) {
                        return;
                    }
                    if (Arrays.equals(bArr2, y)) {
                        byte[] bArr3 = new byte[readInt];
                        if (a94Var.read(bArr3) == readInt) {
                            int readInt2 = a94Var.readInt();
                            CRC32 crc32 = new CRC32();
                            crc32.update(bArr2);
                            crc32.update(bArr3);
                            if (((int) crc32.getValue()) == readInt2) {
                                this.i = i;
                                u(0, bArr3);
                                A();
                                x(new a94(bArr3));
                                return;
                            }
                            throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + xnh.a(bArr2));
                    }
                    int i2 = readInt + 4;
                    a94Var.a(i2);
                    length = i + i2;
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                ej6.n("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final void j(a94 a94Var) {
        boolean z2 = m;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + a94Var);
        }
        a94Var.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        a94Var.read(bArr);
        a94Var.read(bArr2);
        a94Var.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        a94Var.a(i - a94Var.c);
        a94Var.read(bArr4);
        f(new a94(bArr4), i, 5);
        a94Var.a(i3 - a94Var.c);
        a94Var.b = ByteOrder.BIG_ENDIAN;
        int readInt = a94Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = a94Var.readUnsignedShort();
            int readUnsignedShort2 = a94Var.readUnsignedShort();
            if (readUnsignedShort == H.a) {
                short readShort = a94Var.readShort();
                short readShort2 = a94Var.readShort();
                b94 c = b94.c(readShort, this.g);
                b94 c2 = b94.c(readShort2, this.g);
                HashMap[] hashMapArr = this.e;
                hashMapArr[0].put("ImageLength", c);
                hashMapArr[0].put("ImageWidth", c2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            a94Var.a(readUnsignedShort2);
        }
    }

    public final void k(e94 e94Var) {
        r(e94Var);
        v(e94Var, 0);
        z(e94Var, 0);
        z(e94Var, 5);
        z(e94Var, 4);
        A();
        if (this.d == 8) {
            HashMap[] hashMapArr = this.e;
            b94 b94Var = (b94) hashMapArr[1].get("MakerNote");
            if (b94Var != null) {
                e94 e94Var2 = new e94(b94Var.d);
                e94Var2.b = this.g;
                e94Var2.a(6);
                v(e94Var2, 9);
                b94 b94Var2 = (b94) hashMapArr[9].get("ColorSpace");
                if (b94Var2 != null) {
                    hashMapArr[1].put("ColorSpace", b94Var2);
                }
            }
        }
    }

    public final void l(e94 e94Var) {
        if (m) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + e94Var);
        }
        k(e94Var);
        HashMap[] hashMapArr = this.e;
        b94 b94Var = (b94) hashMapArr[0].get("JpgFromRaw");
        if (b94Var != null) {
            f(new a94(b94Var.d), (int) b94Var.c, 5);
        }
        b94 b94Var2 = (b94) hashMapArr[0].get("ISO");
        b94 b94Var3 = (b94) hashMapArr[1].get("PhotographicSensitivity");
        if (b94Var2 != null && b94Var3 == null) {
            hashMapArr[1].put("PhotographicSensitivity", b94Var2);
        }
    }

    public final void m(a94 a94Var) {
        if (m) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + a94Var);
        }
        a94Var.b = ByteOrder.LITTLE_ENDIAN;
        a94Var.a(B.length);
        int readInt = a94Var.readInt() + 8;
        byte[] bArr = C;
        a94Var.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (a94Var.read(bArr2) == 4) {
                    int readInt2 = a94Var.readInt();
                    int i = length + 8;
                    if (Arrays.equals(D, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (a94Var.read(bArr3) == readInt2) {
                            this.i = i;
                            u(0, bArr3);
                            x(new a94(bArr3));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + xnh.a(bArr2));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i + readInt2;
                    if (length == readInt) {
                        return;
                    }
                    if (length <= readInt) {
                        a94Var.a(readInt2);
                    } else {
                        throw new IOException("Encountered WebP file with invalid chunk size");
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                ej6.n("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void n(a94 a94Var, HashMap hashMap) {
        b94 b94Var = (b94) hashMap.get("JPEGInterchangeFormat");
        b94 b94Var2 = (b94) hashMap.get("JPEGInterchangeFormatLength");
        if (b94Var != null && b94Var2 != null) {
            int e = b94Var.e(this.g);
            int e2 = b94Var2.e(this.g);
            if (this.d == 7) {
                e += this.j;
            }
            if (e > 0 && e2 > 0 && this.a == null && this.c == null && this.b == null) {
                a94Var.skip(e);
                a94Var.read(new byte[e2]);
            }
            if (m) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + e + ", length: " + e2);
            }
        }
    }

    public final void o(String str) {
        boolean z2;
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.c = null;
            this.a = str;
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(str);
                    try {
                        try {
                            g94.c(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                            z2 = true;
                        } catch (Exception unused) {
                            if (m) {
                                Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                            }
                            z2 = false;
                        }
                        if (z2) {
                            this.b = fileInputStream2.getFD();
                        } else {
                            this.b = null;
                        }
                        q(fileInputStream2);
                        try {
                            fileInputStream2.close();
                        } catch (Exception unused2) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException e) {
                    throw e;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            i3g.j("filename cannot be null");
        }
    }

    public final boolean p(HashMap hashMap) {
        b94 b94Var = (b94) hashMap.get("ImageLength");
        b94 b94Var2 = (b94) hashMap.get("ImageWidth");
        if (b94Var != null && b94Var2 != null) {
            int e = b94Var.e(this.g);
            int e2 = b94Var2.e(this.g);
            if (e <= 512 && e2 <= 512) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q(InputStream inputStream) {
        boolean z2 = m;
        if (inputStream != null) {
            for (int i = 0; i < I.length; i++) {
                try {
                    try {
                        this.e[i] = new HashMap();
                    } finally {
                        a();
                        if (z2) {
                            s();
                        }
                    }
                } catch (IOException | UnsupportedOperationException e) {
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (z2) {
                        s();
                        return;
                    }
                    return;
                }
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            int g = g(bufferedInputStream);
            this.d = g;
            if (g != 4 && g != 9 && g != 13 && g != 14) {
                e94 e94Var = new e94(bufferedInputStream);
                int i2 = this.d;
                if (i2 == 12) {
                    e(e94Var);
                } else if (i2 == 7) {
                    h(e94Var);
                } else if (i2 == 10) {
                    l(e94Var);
                } else {
                    k(e94Var);
                }
                e94Var.b(this.i);
                x(e94Var);
            } else {
                a94 a94Var = new a94(bufferedInputStream);
                int i3 = this.d;
                if (i3 == 4) {
                    f(a94Var, 0, 0);
                } else if (i3 == 13) {
                    i(a94Var);
                } else if (i3 == 9) {
                    j(a94Var);
                } else if (i3 == 14) {
                    m(a94Var);
                }
            }
            if (z2) {
                return;
            }
            return;
        }
        i3g.j("inputstream shouldn't be null");
    }

    public final void r(e94 e94Var) {
        ByteOrder t2 = t(e94Var);
        this.g = t2;
        e94Var.b = t2;
        int readUnsignedShort = e94Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && readUnsignedShort != 42) {
            bs3.c(Integer.toHexString(readUnsignedShort), "Invalid start code: ");
            return;
        }
        int readInt = e94Var.readInt();
        if (readInt >= 8) {
            int i2 = readInt - 8;
            if (i2 > 0) {
                e94Var.a(i2);
                return;
            }
            return;
        }
        ej6.n(mob.j(readInt, "Invalid first Ifd offset: "));
    }

    public final void s() {
        int i = 0;
        while (true) {
            HashMap[] hashMapArr = this.e;
            if (i < hashMapArr.length) {
                StringBuilder m2 = mob.m(i, "The size of tag group[", "]: ");
                m2.append(hashMapArr[i].size());
                Log.d("ExifInterface", m2.toString());
                for (Map.Entry entry : hashMapArr[i].entrySet()) {
                    b94 b94Var = (b94) entry.getValue();
                    Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + b94Var.toString() + ", tagValue: '" + b94Var.f(this.g) + "'");
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void u(int i, byte[] bArr) {
        e94 e94Var = new e94(bArr);
        r(e94Var);
        v(e94Var, i);
    }

    public final void v(defpackage.e94 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f94.v(e94, int):void");
    }

    public final void w(int i, String str, String str2) {
        HashMap[] hashMapArr = this.e;
        if (!hashMapArr[i].isEmpty() && hashMapArr[i].get(str) != null) {
            HashMap hashMap = hashMapArr[i];
            hashMap.put(str2, hashMap.get(str));
            hashMapArr[i].remove(str);
        }
    }

    public final void x(a94 a94Var) {
        b94 b94Var;
        int e;
        HashMap hashMap = this.e[4];
        b94 b94Var2 = (b94) hashMap.get("Compression");
        if (b94Var2 != null) {
            int e2 = b94Var2.e(this.g);
            if (e2 != 1) {
                if (e2 != 6) {
                    if (e2 != 7) {
                        return;
                    }
                } else {
                    n(a94Var, hashMap);
                    return;
                }
            }
            b94 b94Var3 = (b94) hashMap.get("BitsPerSample");
            if (b94Var3 != null) {
                int[] iArr = (int[]) b94Var3.g(this.g);
                int[] iArr2 = p;
                if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (b94Var = (b94) hashMap.get("PhotometricInterpretation")) != null && (((e = b94Var.e(this.g)) == 1 && Arrays.equals(iArr, q)) || (e == 6 && Arrays.equals(iArr, iArr2))))) {
                    b94 b94Var4 = (b94) hashMap.get("StripOffsets");
                    b94 b94Var5 = (b94) hashMap.get("StripByteCounts");
                    if (b94Var4 != null && b94Var5 != null) {
                        long[] b = xnh.b(b94Var4.g(this.g));
                        long[] b2 = xnh.b(b94Var5.g(this.g));
                        if (b != null && b.length != 0) {
                            if (b2 != null && b2.length != 0) {
                                if (b.length != b2.length) {
                                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                                    return;
                                }
                                long j = 0;
                                for (long j2 : b2) {
                                    j += j2;
                                }
                                byte[] bArr = new byte[(int) j];
                                this.h = true;
                                int i = 0;
                                int i2 = 0;
                                for (int i3 = 0; i3 < b.length; i3++) {
                                    int i4 = (int) b[i3];
                                    int i5 = (int) b2[i3];
                                    if (i3 < b.length - 1 && i4 + i5 != b[i3 + 1]) {
                                        this.h = false;
                                    }
                                    int i6 = i4 - i;
                                    if (i6 < 0) {
                                        Log.d("ExifInterface", "Invalid strip offset value");
                                        return;
                                    }
                                    long j3 = i6;
                                    if (a94Var.skip(j3) != j3) {
                                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                                        return;
                                    }
                                    int i7 = i + i6;
                                    byte[] bArr2 = new byte[i5];
                                    if (a94Var.read(bArr2) != i5) {
                                        Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                                        return;
                                    }
                                    i = i7 + i5;
                                    System.arraycopy(bArr2, 0, bArr, i2, i5);
                                    i2 += i5;
                                }
                                if (this.h) {
                                    long j4 = b[0];
                                    return;
                                }
                                return;
                            }
                            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                            return;
                        }
                        Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                        return;
                    }
                    return;
                }
            }
            if (m) {
                Log.d("ExifInterface", "Unsupported data type value");
                return;
            }
            return;
        }
        n(a94Var, hashMap);
    }

    public final void y(int i, int i2) {
        HashMap[] hashMapArr = this.e;
        boolean isEmpty = hashMapArr[i].isEmpty();
        boolean z2 = m;
        if (!isEmpty && !hashMapArr[i2].isEmpty()) {
            b94 b94Var = (b94) hashMapArr[i].get("ImageLength");
            b94 b94Var2 = (b94) hashMapArr[i].get("ImageWidth");
            b94 b94Var3 = (b94) hashMapArr[i2].get("ImageLength");
            b94 b94Var4 = (b94) hashMapArr[i2].get("ImageWidth");
            if (b94Var != null && b94Var2 != null) {
                if (b94Var3 != null && b94Var4 != null) {
                    int e = b94Var.e(this.g);
                    int e2 = b94Var2.e(this.g);
                    int e3 = b94Var3.e(this.g);
                    int e4 = b94Var4.e(this.g);
                    if (e < e3 && e2 < e4) {
                        HashMap hashMap = hashMapArr[i];
                        hashMapArr[i] = hashMapArr[i2];
                        hashMapArr[i2] = hashMap;
                    }
                } else if (z2) {
                    Log.d("ExifInterface", "Second image does not contain valid size information");
                }
            } else if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
            }
        } else if (z2) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    public final void z(e94 e94Var, int i) {
        b94 c;
        b94 c2;
        HashMap[] hashMapArr = this.e;
        b94 b94Var = (b94) hashMapArr[i].get("DefaultCropSize");
        b94 b94Var2 = (b94) hashMapArr[i].get("SensorTopBorder");
        b94 b94Var3 = (b94) hashMapArr[i].get("SensorLeftBorder");
        b94 b94Var4 = (b94) hashMapArr[i].get("SensorBottomBorder");
        b94 b94Var5 = (b94) hashMapArr[i].get("SensorRightBorder");
        if (b94Var != null) {
            int i2 = b94Var.a;
            ByteOrder byteOrder = this.g;
            if (i2 == 5) {
                d94[] d94VarArr = (d94[]) b94Var.g(byteOrder);
                if (d94VarArr != null && d94VarArr.length == 2) {
                    c = b94.b(d94VarArr[0], this.g);
                    c2 = b94.b(d94VarArr[1], this.g);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(d94VarArr));
                    return;
                }
            } else {
                int[] iArr = (int[]) b94Var.g(byteOrder);
                if (iArr != null && iArr.length == 2) {
                    c = b94.c(iArr[0], this.g);
                    c2 = b94.c(iArr[1], this.g);
                } else {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
            }
            hashMapArr[i].put("ImageWidth", c);
            hashMapArr[i].put("ImageLength", c2);
        } else if (b94Var2 != null && b94Var3 != null && b94Var4 != null && b94Var5 != null) {
            int e = b94Var2.e(this.g);
            int e2 = b94Var4.e(this.g);
            int e3 = b94Var5.e(this.g);
            int e4 = b94Var3.e(this.g);
            if (e2 > e && e3 > e4) {
                b94 c3 = b94.c(e2 - e, this.g);
                b94 c4 = b94.c(e3 - e4, this.g);
                hashMapArr[i].put("ImageLength", c3);
                hashMapArr[i].put("ImageWidth", c4);
            }
        } else {
            b94 b94Var6 = (b94) hashMapArr[i].get("ImageLength");
            b94 b94Var7 = (b94) hashMapArr[i].get("ImageWidth");
            if (b94Var6 == null || b94Var7 == null) {
                b94 b94Var8 = (b94) hashMapArr[i].get("JPEGInterchangeFormat");
                b94 b94Var9 = (b94) hashMapArr[i].get("JPEGInterchangeFormatLength");
                if (b94Var8 != null && b94Var9 != null) {
                    int e5 = b94Var8.e(this.g);
                    int e6 = b94Var8.e(this.g);
                    e94Var.b(e5);
                    byte[] bArr = new byte[e6];
                    e94Var.read(bArr);
                    f(new a94(bArr), e5, i);
                }
            }
        }
    }

    public f94(String str) {
        c94[][] c94VarArr = I;
        this.e = new HashMap[c94VarArr.length];
        this.f = new HashSet(c94VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            o(str);
        } else {
            i3g.j("filename cannot be null");
            throw null;
        }
    }

    public f94(File file) {
        c94[][] c94VarArr = I;
        this.e = new HashMap[c94VarArr.length];
        this.f = new HashSet(c94VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            o(file.getAbsolutePath());
        } else {
            i3g.j("file cannot be null");
            throw null;
        }
    }
}
